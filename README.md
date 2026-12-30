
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

