import asyncio
import websockets

async def echo_handler(websocket, path):
    async for message in websocket:
        print("Server side -> receive message: ", message)
        # 将收到的消息原样返回
        await websocket.send(message)

async def start_server():
    server = await websockets.serve(echo_handler, "localhost", 8765)
    print("WebSocket服务器已启动...")
    await server.wait_closed()

if __name__ == "__main__":
    asyncio.run(start_server())
