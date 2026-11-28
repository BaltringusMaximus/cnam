from threading import Thread, Lock, Semaphore, Event, BoundedSemaphore
import time
import random
buffer = [None]*10
numberOfCycles = 0

readEvent = Event()
prodEvent = Event()
lockBuffer = Lock()
semProd = Semaphore(10)
semCons = Semaphore(0) #FFFFFFFFFFFUCH it was that easy FFS


#semCons = Semaphore(10)
def threadProducer(id):
    global buffer
    bElementPut = True
    bMustWait = False
    while True:
        time.sleep(random.random())
        a = random.randrange(0,100)
        
        semProd.acquire()
        with lockBuffer:
#            semCons.release()
#            semProd.acquire()
            buffer[buffer.index(None)] = a        
        
            print("prod",a)
            print("+",buffer)
        semCons.release()


def threadConsumer(id):
    global buffer
    bMustWait = False
    while True:
        time.sleep(random.random())
        semCons.acquire()       
        with lockBuffer:
            
            i = 0
            while (buffer[i] == None and i < len(buffer)-1):
                i = i+1
            a = buffer[i]
            buffer[i] = None
            print("cons",a)
            print("-",buffer)
        semProd.release()
#            semCons.acquire()


            
print(buffer)
'''
thread1 = Thread(target = threadProducer, args= (1,))
thread2 = Thread(target = threadProducer, args= (2,))
thread3 = Thread(target = threadConsumer, args= (3,))
thread4 = Thread(target = threadConsumer, args= (4,))
thread5 = Thread(target = threadConsumer, args= (5,))
thread1.start()
thread2.start()
thread3.start()
thread4.start()
thread5.start()
Thread(target = threadProducer, args= (6,)).start()
'''
for i in range(10):
    Thread(target = threadProducer, args= (i,)).start()

for i in range(10):
    Thread(target = threadConsumer, args= (i,)).start()
