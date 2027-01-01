
```
Main Thread
    |
    |-- Create Thread-1
    |-- Create Thread-2
    |
    |-- Start Thread-1
    |-- Start Thread-2
    |
    |       Thread-1 ──┐
    |                  ├── Compete for Class Lock
    |       Thread-2 ──┘
    |                       |
    |                  count++
    |                  (1000 times each)
    |
    |-- join() both threads
    |
    |-- Print count = 2000



P II
    
      Counter.class
      [Class Lock]
           |
   -----------------
   |               |
  obj1            obj2
[Object Lock]   [Object Lock]


```



`join()` is normally called when a thread is in the **RUNNABLE state** (started but not yet terminated).

- **NEW:** `join()` returns immediately; the thread hasn't started.
- **RUNNABLE:** Calling thread waits for the target thread to finish.
- **TERMINATED:** `join()` returns immediately because the thread has finished.

**Remember:** `join()` does not change the target thread's state. It makes the calling thread wait (usually in the `WAITING` state).

join() means: Wait for another thread to finish before continuing execution.


***`with static`**
- Only one count belongs to the class.
- Both threads access and update the same counter.
- Both threads contribute to the final value of 2000.



***`different output possible`**
```
System.out.println("Main running"); // 1

t1.start();
t2.start();

System.out.println("Main running"); // 2

Possible output 1
Main running
s Thread-0
x Thread-1
Main running


Possible output 2
Main running
Main running
x Thread-1
s Thread-0


Possible output 3
Main running
x Thread-1
Main running
s Thread-0

Remember:
- First Main running always prints first.
- Second Main running can appear before or after the worker threads' print statements.
- The order between t1 and t2 is not guaranteed.

```
