import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;

public class MemoryManagement {

    public static void main(String[] args) {
        WeakReference<MemoryManagement> memoryManagementWeakReference = new WeakReference<>(new MemoryManagement()); // Weak Reference

        SoftReference<MemoryManagement> memoryManagementSoftReference = new SoftReference<>(new MemoryManagement()); // Soft Reference

        String str = new String("Hello"); // Strong Reference
    }
}

// WeakReference : untill garbage collector runs, it will be there. Once garbage collector runs, it will be removed.
// It is used to avoid memory leaks.
// It is used to cache large objects.

/** SOFT REFERENCE **/
// Soft reference objects are cleared by Garbage Collector before OutOfMemoryError occurs. It is used to cache large objects.
// When it's very urgent and required memory then only it will be cleared by Garbage Collector.
// if there is space then GC will allow to object let it be there. If there is no space then it will be removed.
