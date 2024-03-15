# import matplotlib.pyplot as plt
# import numpy as np

# x = np.linspace(-5, 5, 100)  # 生成 x 值的范围
# y = x**2  # 计算对应的 y 值

# plt.plot(x, y)  # 画出函数图
# plt.xlabel('x')  # 设置 x 轴标签
# plt.ylabel('y')  # 设置 y 轴标签
# plt.title('Graph of y = x^2')  # 设置标题
# # plt.grid(True) 
# plt.show()

import matplotlib.pyplot as plt
import numpy as np

x = np.linspace(-2*np.pi, 2*np.pi, 100)  # 生成 x 值的范围
y = np.sin(x)  # 计算对应的 y 值

plt.plot(x, y)  # 画出函数图
plt.xlabel('x')  # 设置 x 轴标签
plt.ylabel('y')  # 设置 y 轴标签
plt.title('Graph of y = sin(x)')  # 设置标题
plt.grid(True)  # 显示网格
plt.show()  # 显示图像