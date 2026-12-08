#include <jni.h>
#include <string>

// منطق برنامه اصلی: نام خانوادگی + فاصله + نام
extern "C"
JNIEXPORT jstring JNICALL
Java_com_example_stringname_MainActivity_combineNames(
        JNIEnv* env,
        jobject /* this */,
        jstring lastName,
        jstring firstName) {

    const char* lastChars = env->GetStringUTFChars(lastName, nullptr);
    const char* firstChars = env->GetStringUTFChars(firstName, nullptr);

    std::string result = std::string(lastChars) + " " + std::string(firstChars);

    env->ReleaseStringUTFChars(lastName, lastChars);
    env->ReleaseStringUTFChars(firstName, firstChars);

    return env->NewStringUTF(result.c_str());
}
