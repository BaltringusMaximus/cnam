from threading import Thread, Lock, Semaphore
import time
import random

counter = 0
lock = Lock()
lockActive = Lock()
lockReached = Lock()
sem = Semaphore(5)
reached = False
active = 0

def fThread(id):
    global counter
    global active
    global reached
    for i in range(1,11):
        print(f'Thread {id} : {i}')
        s = random.random()
#        print(s)
#        time.sleep(s)
    for i in range(100000):
#        with lock:
#            counter +=1
        lock.acquire()
        counter += 1
        lock.release()
    time.sleep(2*s+1)
    print(f'thread {id} before sem')
    with sem:
        with lockActive:
            active += 1
            print("thread n°",id," work for ", f'{2*s+1:.2f}'," active threads:", active)
            if active  == 5:
                with lockReached:
                    reached = True
        
        while (reached == False):
            try:
                lockReached.release()
            except:
                pass
            i = 0
            time.sleep(random.random())
            lockReached.acquire()
            print("acquired lockReach" ,id)
#        print(id)
        try:
            lockReached.release()
            print("released lockReached")
        except:
            pass
        with lockActive:
            active -= 1
    print(f'thread {id} after sem')
    with lockActive:
        if (active == 0):
            with lockReached:
                reached == False



    
#        print(id, counter)

thread1 = Thread(target = fThread, args = (1, ))
thread2 = Thread(target = fThread, args = (2, ))
thread3 = Thread(target = fThread, args = (3, ))
thread4 = Thread(target = fThread, args = (4, ))
thread5 = Thread(target = fThread, args = (5, ))
thread1.start()

thread2.start()
thread3.start()
thread4.start()
thread5.start()
thread1.join()
thread2.join()

thread3.join()
thread4.join()
thread5.join()

print(counter)
