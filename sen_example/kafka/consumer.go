package kafka

import (
	"context"
	"fmt"
	"log"
	"os"
	"os/signal"
	"sync"
	"syscall"

	"github.com/Shopify/sarama"
)

type ReaderFunc func(msg *sarama.ConsumerMessage) (submittable bool, err error)

type Consumer struct {
	name       string
	readerFunc ReaderFunc
}

func (consumer *Consumer) Setup(sarama.ConsumerGroupSession) error {
	return nil
}

func (consumer *Consumer) Cleanup(sarama.ConsumerGroupSession) error {
	return nil
}

func (consumer *Consumer) ConsumeClaim(session sarama.ConsumerGroupSession, claim sarama.ConsumerGroupClaim) error {
	fmt.Printf("claim %v init offset: %v, partition: %v\n", claim.Topic(), claim.InitialOffset(), claim.Partition())

	// Wait util the consumer session has been established
	// for {
	// 	if session == nil {
	// 		time.Sleep(100 * time.Millisecond)
	// 	} else {
	// 		break
	// 	}
	// }

	// rwLock := new(sync.RWMutex)
	// cMsg := make([]*sarama.ConsumerMessage, 0, 1000)
	// t := time.NewTicker(time.Duration(100) * time.Millisecond)

	// go func() {
	// 	for {
	// 		select {
	// 		case <-t.C:
	// 			if len(cMsg) > 0 {
	// 				rwLock.Lock()
	// 				ccMsg := make([]*sarama.ConsumerMessage, 0, 1000)
	// 				ccMsg = append(ccMsg, cMsg...)

	// 				cMsg = make([]*sarama.ConsumerMessage, 0, 1000)
	// 				rwLock.Unlock()
	// 				if consumer.readerFunc != nil {
	// 					for _, msg := range ccMsg {
	// 						_, err := consumer.readerFunc(msg)
	// 						if err != nil {
	// 							fmt.Printf("Consumer read message failed: %v\n", err)
	// 						}
	// 					}
	// 				}
	// 			}
	// 		default:
	// 		}
	// 	}
	// }()

	fmt.Println("Wait and range messages ...")
	var count int
	for message := range claim.Messages() {
		count++
		fmt.Printf("Count: %d, topic = %s, key = %s, value = %v, partition = %v, offset = %v\n",
			count,
			message.Topic,
			string(message.Key),
			string(message.Value),
			message.Partition,
			message.Offset)
		if consumer.readerFunc != nil {
			_, err := consumer.readerFunc(message)
			if err != nil {
				fmt.Printf("Consumer reader func, err: %v\n", err)
			}
		}
		// rwLock.Lock()
		// if len(message.Value) != 0 {
		// 	cMsg = append(cMsg, message)
		// }
		// rwLock.Unlock()
		session.MarkMessage(message, "")
	}

	return nil
}

func ConsumerGroupLoop(config *sarama.Config, broker, group string, topics ...string) {
	consumer := Consumer{
		//ready: make(chan bool),
	}

	ctx, cancel := context.WithCancel(context.Background())
	client, err := sarama.NewConsumerGroup([]string{broker}, group, config)
	if err != nil {
		log.Panicf("Error creating consumer group client: %v", err)
	}

	fmt.Println("#####  Broker: ", broker)
	fmt.Printf("Topics: %v\n", topics)
	wg := &sync.WaitGroup{}
	wg.Add(1)

	go func() {
		defer wg.Done()
		for {
			if err := client.Consume(ctx, topics, &consumer); err != nil {
				log.Panicf("Error from consumer: %v", err)
			}

			if ctx.Err() != nil {
				return
			}

		}
	}()

	sigterm := make(chan os.Signal, 1)
	signal.Notify(sigterm, syscall.SIGINT, syscall.SIGTERM)
	select {
	case <-ctx.Done():
		log.Println("terminating: context cancelled")
	case <-sigterm:
		cancel()
		log.Println("terminating: via signal")
	}

	wg.Wait()
	if err = client.Close(); err != nil {
		log.Panicf("Error closing client: %v", err)
	}
}
