import numpy as np
import matplotlib.pyplot as plt

data = np.loadtxt(open("data2.txt", "rb"), delimiter=",", skiprows=1)


plt.plot(data[1::,0], data[1::,1]*1000000.,label='Insertion Sort')
plt.plot(data[1::,0], data[1::,2]*1000000.,label='Merge Sort')
plt.xlabel('input size')
plt.ylabel('time (microseconds)')
plt.legend()
plt.show()
