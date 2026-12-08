package classes;

public class singletonClass {
}

// This class objective is to create one and only one object.
// It is used in logging, caching, thread pools, database connections(there should be only one connection to the DB), etc.
// It is used in scenarios where we need to restrict the instantiation of a class to only one object.
// It is used in scenarios where we need to restrict the number of instances that can be created.
// ways to create singleton class:
// 1. Eager Initialization
// 2. Static Block Initialization
// 3. Lazy Initialization
// 4. Thread Safe Singleton
// 5. Bill Pugh Singleton Implementation
// 6. Enum Singleton
// 7. Reflection Singleton


// All the static variables are preloaded into the memory.

// 1. Eager Initialization
// In this method, the instance of the Singleton Class is created at the time of class loading.
// It is the easiest method to create a singleton class but it has a drawback that instance is created even though client application might not be using it.
// If your singleton class is not using a lot of resources, this is the approach to use.
// It is thread safe because the instance is created when the class is loaded.
// It is not lazy initialization.
// It is not recommended because it may lead to resource wastage.
// It may lead to memory wastage because instance is created even though client application might not be using it.
// It is not recommended to use.
class EagerInitialization{
    // eagerly created object at the time of class loading.
    private static final EagerInitialization instance = new EagerInitialization(); // private static final: so that it can be accessed only within the class.
    private EagerInitialization(){} // private: so no other class can call this constructor using new keyword.

    public static EagerInitialization getInstance(){ // static: so that it can be called without creating an object.
        return instance;
        // disadvantage: so if you don't call this method, but object is created so eagerly and stored in memory
    }
}

// 2. Static Block Initialization
// In this method, the instance of the Singleton Class is created in the static block that provides option for exception handling.
// It is similar to eager initialization but it has the added advantage of handling exceptions.
// It is thread safe because the instance is created when the class is loaded.
// It is not lazy initialization.
// It is not recommended because it may lead to resource wastage.
// It may lead to memory wastage because instance is created even though client application might not be using it.
class StaticBlockInitialization {
    private static final StaticBlockInitialization instance;
    private StaticBlockInitialization() {
    }
    static {
        try {
            instance = new StaticBlockInitialization();
        } catch (Exception e) {
            throw new RuntimeException("Exception occurred in creating singleton instance");
        }
    }
    public static StaticBlockInitialization getInstance() {
        return instance;
    }
}

// 3. Lazy Initialization
// In this method, the instance of the Singleton Class is created when the getInstance() method is called for the first time.
// It is not thread safe because multiple threads can access it at the same time.
// It is recommended to use because it is lazy initialization.
class LazyInitialization {
    private static LazyInitialization instance;
    private LazyInitialization() {
    }
    public static LazyInitialization getInstance() {
        if (instance == null) {
            // disadvantage: Thread1 and Thread2 are accessing this method at the same time. So, it is not thread safe. Both threads can create their own instance.
            instance = new LazyInitialization();
        }
        return instance;
    }
}

// 4. Thread Safe Singleton (Synchronized Method)
// In this method, the instance of the Singleton Class is created when the getInstance() method is called for the first time.
// It is thread safe because it is synchronized.
// It is not recommended to use because it is synchronized.
// Synchronized: Only one thread can access the method at a time.
// lock: It is used to restrict multiple threads to access the same method at the same time. T1 will come, lock it, create object
// unlock: It is used to release the lock. So that other threads can access the method. T1 unlock it.
// Synchronization is expensive.
class ThreadSafeSingleton {
    private static ThreadSafeSingleton instance;
    private ThreadSafeSingleton() {
    }
    public static synchronized ThreadSafeSingleton getInstance() {
        if (instance == null) {
            instance = new ThreadSafeSingleton();
        }
        return instance;
        // disadvantage:
        // It is slow.
        // Because only one thread can access this method at a time.
        // Suppose 100 threads are there. So, 99 threads are waiting for the 1 thread to complete its execution. And each thread will lock and unlock the method.
    }
}

// 5. Thread Safe Singleton (Double Checked Locking)
// In this method, the instance of the Singleton Class is created when the getInstance() method is called for the first time.
// It is thread safe because it is synchronized.
// It is recommended to use because it is lazy initialization.
// It is the best method to create a singleton class.
// It is the best method to create a singleton class because it is thread safe and lazy initialization.
class ThreadSafeSingletonDoubleCheckedLocking {
    private static volatile ThreadSafeSingletonDoubleCheckedLocking instance;
    private ThreadSafeSingletonDoubleCheckedLocking() {
    }
    public static ThreadSafeSingletonDoubleCheckedLocking getInstance() {
        if (instance == null) {
            synchronized (ThreadSafeSingletonDoubleCheckedLocking.class) {
                if (instance == null) {
                    instance = new ThreadSafeSingletonDoubleCheckedLocking();
                }
            }
        }
        return instance;
        // disadvantage:
        // Memory issue. Suppose T1 came and created object inside core1-cache1. Object's value is still null in memory. T2 came and checked memory object is still null. Didn't happen any sync between two cache, so created object inside core2-cache2.
        // Reordering issue.
        // both the above issue can be solved by : volatile
        // volatile:
        // Any read and write happen to volatile variable, it will happen in main memory. It will not happen in cache. T1 come, create object and directly update the memory, not cache. T2 come and won't check cache, just check memory.
        // It is used to restrict the reordering of the code. It is used to restrict the memory issue.

        // disadvantage of volatile:
        // It is slow. We r not using cache. We r directly using memory. So, it is slow.
    }
}

// 6. Bill Pugh Singleton Implementation
// In this method, the instance of the Singleton Class is created when the getInstance() method is called for the first time.
// It is thread safe because it is static inner class.
// It is recommended to use because it is thread safe.
// It is lazy initialization.
// It is the best method to create a singleton class.
// It is the best method to create a singleton class because it is thread safe and lazy initialization.
class BillPughSingleton {
    private BillPughSingleton() {
    }
    private static class SingletonHelper {
        // private static class: can be accessed only within the class.
        // inner class do not load at the time of start application. They load only after referring it.
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }
    public static BillPughSingleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}

// 7. Enum Singleton
// In this method, the instance of the Singleton Class is created when the getInstance() method is called for the first time.
// All constructors are private by default. So can't call constructor using new keyword.
// in each JAVM only one snapshot of enum is present, so by default enum is singleton only.
// one instance exist per JVM ?
enum EnumSingletonCustom {
    INSTANCE;
}
