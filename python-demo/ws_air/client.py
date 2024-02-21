import asyncio
import websockets

async def send_message():
    uri = "ws://localhost:8765"
    async with websockets.connect(uri) as websocket:
        while True:
            message = input("请输入要发送的消息 (或输入 'exit' 退出): ")
            if message.lower() == 'exit':
                break
            await websocket.send(message)
            response = await websocket.recv()
            print(f"收到服务器的响应: {response}")

if __name__ == "__main__":
    asyncio.run(send_message())
