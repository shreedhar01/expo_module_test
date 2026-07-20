cmake_minimum_required(VERSION 3.8.0)

# Builds libnative-lib.so, loaded from Kotlin via System.loadLibrary("native-lib").
add_library(
    native-lib          # library name -> lib<name>.so
    SHARED              # shared lib (needed by System.loadLibrary)
    native-lib.cpp      # sources live next to this CMakeLists.txt
)

# Link the Android log library so we can use __android_log_print.
find_library(log-lib log)

target_link_libraries(native-lib ${log-lib})
