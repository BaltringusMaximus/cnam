from threading import Thread, Lock, Semaphore
import time
import random
barrier = Semaphore(0)
lockActive = Lock()
active = 0
def fThread(id):
    global active
    time.sleep(random.uniform(1,3))    
    with lockActive:
        active += 1
        print("active = ",active)
        if active == 5:
            print("5 threads active reached! releasing all")
            barrier.release()
            barrier.release()
            barrier.release()
            barrier.release()
            barrier.release()
    print("thread ",id," waiting")
    barrier.acquire()
    print(id," moving on!")

def main():
    for i in range(5):
        Thread(target=fThread,args=(i,)).start()

if __name__ == '__main__':
    main()
