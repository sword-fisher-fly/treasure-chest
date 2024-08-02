package mqtt

import (
	"bytes"
	"io"

	"github.com/eclipse/paho.mqtt.golang/packets"
)

type Header struct {
	packets.FixedHeader
}

// Reference official function: ReadPacket
// ReadPacketHeader only takes the header of the packet which will reduce the consuming time of `unpack` and `pack` the body of the packet.
func ReadPacketHeader(r io.Reader) (*Header, error) {
	var h Header

	b := make([]byte, 1)

	_, err := io.ReadFull(r, b)
	if err != nil {
		return nil, err
	}

	err = h.unpack(b[0], r)
	if err != nil {
		return nil, err
	}

	return &h, err
}

func (h *Header) IsConnectMessage() bool {
	return h.MessageType == byte(packets.Connect)
}

func (h *Header) GetBodySize() int {
	return h.RemainingLength
}

func (h *Header) WriteTo(w io.Writer) error {
	buf := h.pack()
	_, err := buf.WriteTo(w)

	return err
}

func (h *Header) pack() bytes.Buffer {
	var header bytes.Buffer

	header.WriteByte(h.MessageType<<4 | boolToByte(h.Dup)<<3 | h.Qos<<1 | boolToByte(h.Retain))
	header.Write(encodeLength(h.RemainingLength))

	return header
}

func (h *Header) unpack(typeAndFlags byte, r io.Reader) error {
	h.MessageType = typeAndFlags >> 4
	h.Dup = (typeAndFlags>>3)&0x01 > 0
	h.Qos = (typeAndFlags >> 1) & 0x03
	h.Retain = typeAndFlags&0x01 > 0

	var err error
	h.RemainingLength, err = decodeLength(r)

	return err
}
