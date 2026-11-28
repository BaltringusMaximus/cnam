from threading import Thread, Lock, Semaphore, Event
import time
import random
buffer = [None]*10
numberOfCycles = 0

readEvent = Event()
prodEvent = Event()
lockBuffer = Lock()
semBusy = Semaphore(1)

def threadProducer(id):
    global buffer
    bElementPut = True
    bMustWait = False
    while True:
        time.sleep(random.random())
        if bElementPut:
            a = random.randrange(0,100)
            bElementPut = False
#        print("element pending to be put = ",a)
        with lockBuffer:
            if None in buffer:
                buffer[buffer.index(None)] = a
#                print("+",buffer)
                bElementPut = True
#                print("prod ", id, " added a = ",a)
                prodEvent.set()
            else:
#                print("buffer full!")
                bMustWait = True
                readEvent.clear()
        if bMustWait == True:        

            print("prod ",id," waiting for buffer to empty")
            readEvent.wait()
            bMustWait = False
#        print("unlocked producer ",id)

def threadConsumer(id):
    global buffer
    bMustWait = False
    while True:
        time.sleep(random.random())
        with lockBuffer:
            if buffer != [None]*10:
                a = buffer[0]   
                i = 0
                while a == None:
                    a = buffer[i+1]
                    i = i + 1
#                print("read a = ",a)
                buffer[buffer.index(a)] = None
#                print("-",buffer)
                readEvent.set()
            else:
                prodEvent.clear()
#                print("buffer empty! must wait...")
                bMustWait = True
        if bMustWait == True:
            
            print("Cons thread ",id," waiting for buffer to fill up a bit!")
            prodEvent.wait()
            bMustWait = False
#        print("unlocked cons ", id)      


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
for i in range(1):
    Thread(target = threadProducer, args= (i,)).start()

for i in range(10):
    Thread(target = threadConsumer, args= (i,)).start()
