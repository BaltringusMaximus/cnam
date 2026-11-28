from threading import Thread, Lock, Semaphore, Event, BoundedSemaphore
import time
import random
from queue import PriorityQueue
buffer = [None]*10
semBufferR = Semaphore(3)
#semBufferW = Semaphore(1)
lockBuffer = Lock()
reading = 0
lockReading = Lock()
queue = PriorityQueue()

def fThreadRead(id):
    global buffer
#    global PriorityQueue
    while True:
        time.sleep(random.random())
        queue.put((1,1))
        with semBufferR: 
                queue.get()
#                print("r ",semBufferR._value)
#                print(id," reading ", semBufferR._value, " ", buffer)
                print("r",end='')
                queue.task_done()               
#                time.sleep(1)
                pass
    
def fThreadWrite(id):
    global buffer
    while True:
        print("hello!")
        time.sleep(random.random())
        a = random.randint(1,100)
        print("waiting to join...",queue.qsize())
        queue.join()
        print("joined!")
        with lockBuffer:
#            print("i want write")
            semBufferR.acquire()
#            time.sleep(random.random()*2+1)
            semBufferR.acquire()
#            time.sleep(random.random()*2+1)
            semBufferR.acquire()
#            print(id," writing", semBufferR._value)
#            print("i am writin")
            print("w ",semBufferR._value)
            buffer[random.randint(0,9)] = a
#            print("write ", id ," ", buffer)
#            print("i'm done writin")
            time.sleep(1)
            semBufferR.release()
            semBufferR.release()
            semBufferR.release()


for i in range(3):
    Thread(target = fThreadRead, args= (i,)).start()

for i in range(5):
    Thread(target = fThreadWrite, args= (i,)).start()
