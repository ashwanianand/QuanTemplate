#include <jni.h>
#include "Game.hpp"
#include <unordered_set>
#include <map>
#include <vector>

/**
 * Helper functions to convert between Java and C++ types
 */
#include "Game.hpp"
#include <jni.h>
#include <vector>
#include <unordered_set>
#include <map>


// Helper function declarations
std::vector<size_t> convertJavaSetToCppVector(JNIEnv *env, jobject javaSet);
std::vector<size_t> convertJavaMapToCppVector(JNIEnv *env, jobject javaMap);
std::vector<std::unordered_set<size_t>> convertJavaMapOfSetsToCpp(JNIEnv *env, jobject javaMap);
std::unordered_set<size_t> convertJavaSetToCppUnorderedSet(JNIEnv *env, jobject javaSet);
std::vector<size_t> convertOwnershipMapToCpp(JNIEnv *env, jobject javaMap);


mpa::Game convertJavaGameGraphToCpp(JNIEnv *env, jobject javaGameGraph) {
    // Step 1: Get the GameGraph class and its fields
    jclass gameGraphClass = env->GetObjectClass(javaGameGraph);

    // Get fields from GameGraph: vertices, vertexLabels, outgoingEdges, ownership
    jfieldID verticesField = env->GetFieldID(gameGraphClass, "vertices", "Ljava/util/HashSet;");
    jfieldID vertexLabelsField = env->GetFieldID(gameGraphClass, "vertexLabels", "Ljava/util/HashMap;");
    jfieldID outgoingEdgesField = env->GetFieldID(gameGraphClass, "outgoingEdges", "Ljava/util/HashMap;");
    jfieldID ownershipField = env->GetFieldID(gameGraphClass, "ownership", "Ljava/util/HashMap;");

    // Extract vertices
    jobject vertices = env->GetObjectField(javaGameGraph, verticesField);
    std::vector<size_t> cppVertices = convertJavaSetToCppVector(env, vertices);

    // Extract vertexLabels (Java HashMap<Integer, Integer>)
    jobject vertexLabels = env->GetObjectField(javaGameGraph, vertexLabelsField);
    std::vector<size_t> vert_id = convertJavaMapToCppVector(env, vertexLabels);

    // Extract outgoingEdges (Java HashMap<Integer, HashSet<Integer>>)
    jobject outgoingEdges = env->GetObjectField(javaGameGraph, outgoingEdgesField);
    std::vector<std::unordered_set<size_t>> tr = convertJavaMapOfSetsToCpp(env, outgoingEdges);

    // Extract ownership (Java HashMap<Integer, GameGraph.Player>)
    jobject ownership = env->GetObjectField(javaGameGraph, ownershipField);
    std::vector<size_t> ownershipVec = convertOwnershipMapToCpp(env, ownership);

    // Step 2: Create the Game object
    size_t n_vert = cppVertices.size(); // Number of vertices
    std::vector<size_t> colors = vert_id; // Assuming colors are vertexLabels (adjust if needed)

    // Construct the Game object
    mpa::Game game(n_vert, ownershipVec, tr, colors);

    return game;
}

// Helper Functions
std::vector<size_t> convertJavaSetToCppVector(JNIEnv *env, jobject javaSet) {
    std::vector<size_t> cppVector;

    if (javaSet == nullptr) {
        return cppVector;
    }

    jclass setClass = env->FindClass("java/util/Set");
    if (setClass == nullptr) {
        return cppVector;
    }

    jmethodID iteratorMethod = env->GetMethodID(setClass, "iterator", "()Ljava/util/Iterator;");
    if (iteratorMethod == nullptr) {
        env->DeleteLocalRef(setClass);
        return cppVector;
    }

    jobject iterator = env->CallObjectMethod(javaSet, iteratorMethod);
    if (iterator == nullptr) {
        env->DeleteLocalRef(setClass);
        return cppVector;
    }

    jclass iteratorClass = env->GetObjectClass(iterator);
    if (iteratorClass == nullptr) {
        env->DeleteLocalRef(iterator);
        env->DeleteLocalRef(setClass);
        return cppVector;
    }

    jmethodID hasNextMethod = env->GetMethodID(iteratorClass, "hasNext", "()Z");
    jmethodID nextMethod = env->GetMethodID(iteratorClass, "next", "()Ljava/lang/Object;");
    if (hasNextMethod == nullptr || nextMethod == nullptr) {
        env->DeleteLocalRef(iteratorClass);
        env->DeleteLocalRef(iterator);
        env->DeleteLocalRef(setClass);
        return cppVector;
    }

    jclass longClass = env->FindClass("java/lang/Long");
    if (longClass == nullptr) {
        env->DeleteLocalRef(iteratorClass);
        env->DeleteLocalRef(iterator);
        env->DeleteLocalRef(setClass);
        return cppVector;
    }

    jmethodID longValueMethod = env->GetMethodID(longClass, "longValue", "()J");
    if (longValueMethod == nullptr) {
        env->DeleteLocalRef(longClass);
        env->DeleteLocalRef(iteratorClass);
        env->DeleteLocalRef(iterator);
        env->DeleteLocalRef(setClass);
        return cppVector;
    }

    while (env->CallBooleanMethod(iterator, hasNextMethod)) {
        jobject element = env->CallObjectMethod(iterator, nextMethod);
        if (element != nullptr) {
            jlong value = env->CallLongMethod(element, longValueMethod);
            cppVector.push_back(static_cast<size_t>(value));
            env->DeleteLocalRef(element);
        }
    }

    env->DeleteLocalRef(longClass);
    env->DeleteLocalRef(iteratorClass);
    env->DeleteLocalRef(iterator);
    env->DeleteLocalRef(setClass);

    return cppVector;
}

std::vector<size_t> convertJavaMapToCppVector(JNIEnv *env, jobject javaMap) {
    std::vector<size_t> cppVector;

    jclass mapClass = env->GetObjectClass(javaMap);
    jmethodID entrySetMethod = env->GetMethodID(mapClass, "entrySet", "()Ljava/util/Set;");
    jobject entrySet = env->CallObjectMethod(javaMap, entrySetMethod);

    jclass setClass = env->GetObjectClass(entrySet);
    jmethodID iteratorMethod = env->GetMethodID(setClass, "iterator", "()Ljava/util/Iterator;");
    jobject iterator = env->CallObjectMethod(entrySet, iteratorMethod);

    jclass iteratorClass = env->GetObjectClass(iterator);
    jmethodID hasNextMethod = env->GetMethodID(iteratorClass, "hasNext", "()Z");
    jmethodID nextMethod = env->GetMethodID(iteratorClass, "next", "()Ljava/lang/Object;");

    jclass mapEntryClass = env->FindClass("java/util/Map$Entry");
    jmethodID getKeyMethod = env->GetMethodID(mapEntryClass, "getKey", "()Ljava/lang/Object;");
    jmethodID getValueMethod = env->GetMethodID(mapEntryClass, "getValue", "()Ljava/lang/Object;");

    jclass integerClass = env->FindClass("java/lang/Integer");
    jmethodID intValueMethod = env->GetMethodID(integerClass, "intValue", "()I");

    while (env->CallBooleanMethod(iterator, hasNextMethod)) {
        jobject entry = env->CallObjectMethod(iterator, nextMethod);
        jobject value = env->CallObjectMethod(entry, getValueMethod);

        jint intValue = env->CallIntMethod(value, intValueMethod);
        cppVector.push_back(static_cast<size_t>(intValue));
    }

    return cppVector;
}

std::vector<std::unordered_set<size_t>> convertJavaMapOfSetsToCpp(JNIEnv *env, jobject javaMap) {
    std::vector<std::unordered_set<size_t>> cppVector;

    jclass mapClass = env->GetObjectClass(javaMap);
    jmethodID entrySetMethod = env->GetMethodID(mapClass, "entrySet", "()Ljava/util/Set;");
    jobject entrySet = env->CallObjectMethod(javaMap, entrySetMethod);

    jclass setClass = env->GetObjectClass(entrySet);
    jmethodID iteratorMethod = env->GetMethodID(setClass, "iterator", "()Ljava/util/Iterator;");
    jobject iterator = env->CallObjectMethod(entrySet, iteratorMethod);

    jclass iteratorClass = env->GetObjectClass(iterator);
    jmethodID hasNextMethod = env->GetMethodID(iteratorClass, "hasNext", "()Z");
    jmethodID nextMethod = env->GetMethodID(iteratorClass, "next", "()Ljava/lang/Object;");

    jclass mapEntryClass = env->FindClass("java/util/Map$Entry");
    jmethodID getKeyMethod = env->GetMethodID(mapEntryClass, "getKey", "()Ljava/lang/Object;");
    jmethodID getValueMethod = env->GetMethodID(mapEntryClass, "getValue", "()Ljava/lang/Object;");

    while (env->CallBooleanMethod(iterator, hasNextMethod)) {
        jobject entry = env->CallObjectMethod(iterator, nextMethod);
        jobject valueSet = env->CallObjectMethod(entry, getValueMethod);

        cppVector.push_back(convertJavaSetToCppUnorderedSet(env, valueSet));
    }

    return cppVector;
}

std::unordered_set<size_t> convertJavaSetToCppUnorderedSet(JNIEnv *env, jobject javaSet) {
    std::unordered_set<size_t> cppSet;

    jclass setClass = env->GetObjectClass(javaSet);
    jmethodID iteratorMethod = env->GetMethodID(setClass, "iterator", "()Ljava/util/Iterator;");
    jobject iterator = env->CallObjectMethod(javaSet, iteratorMethod);

    jclass iteratorClass = env->GetObjectClass(iterator);
    jmethodID hasNextMethod = env->GetMethodID(iteratorClass, "hasNext", "()Z");
    jmethodID nextMethod = env->GetMethodID(iteratorClass, "next", "()Ljava/lang/Object;");

    jclass integerClass = env->FindClass("java/lang/Integer");
    jmethodID intValueMethod = env->GetMethodID(integerClass, "intValue", "()I");

    while (env->CallBooleanMethod(iterator, hasNextMethod)) {
        jobject element = env->CallObjectMethod(iterator, nextMethod);
        jint intValue = env->CallIntMethod(element, intValueMethod);
        cppSet.insert(static_cast<size_t>(intValue));
    }

    return cppSet;
}

std::vector<size_t> convertOwnershipMapToCpp(JNIEnv *env, jobject javaMap) {
    std::vector<size_t> cppVector;

    jclass mapClass = env->GetObjectClass(javaMap);
    jmethodID entrySetMethod = env->GetMethodID(mapClass, "entrySet", "()Ljava/util/Set;");
    jobject entrySet = env->CallObjectMethod(javaMap, entrySetMethod);

    jclass setClass = env->GetObjectClass(entrySet);
    jmethodID iteratorMethod = env->GetMethodID(setClass, "iterator", "()Ljava/util/Iterator;");
    jobject iterator = env->CallObjectMethod(entrySet, iteratorMethod);

    jclass iteratorClass = env->GetObjectClass(iterator);
    jmethodID hasNextMethod = env->GetMethodID(iteratorClass, "hasNext", "()Z");
    jmethodID nextMethod = env->GetMethodID(iteratorClass, "next", "()Ljava/lang/Object;");

    jclass mapEntryClass = env->FindClass("java/util/Map$Entry");
    jmethodID getKeyMethod = env->GetMethodID(mapEntryClass, "getKey", "()Ljava/lang/Object;");
    jmethodID getValueMethod = env->GetMethodID(mapEntryClass, "getValue", "()Ljava/lang/Object;");

    jclass enumClass = env->FindClass("GameGraph$Player");
    jmethodID ordinalMethod = env->GetMethodID(enumClass, "ordinal", "()I");

    while (env->CallBooleanMethod(iterator, hasNextMethod)) {
        jobject entry = env->CallObjectMethod(iterator, nextMethod);
        jobject value = env->CallObjectMethod(entry, getValueMethod);

        jint ordinalValue = env->CallIntMethod(value, ordinalMethod);
        cppVector.push_back(static_cast<size_t>(ordinalValue));
    }

    return cppVector;
}

extern "C" JNIEXPORT void JNICALL
Java_com_energygamessolver_solvers_ParityTemplateFinder_findStrategyTemplate(JNIEnv *env, jobject thisObj,
                                    jobject unsafeEdgesMap,
                                    jobject coliveEdgeSetMap,
                                    jobject liveGroupSetList) {

    std::cout << "Begin function call" << std::endl;
    if (unsafeEdgesMap == nullptr || coliveEdgeSetMap == nullptr || liveGroupSetList == nullptr) {
        std::cerr << "Received null Java object!" << std::endl;
        return;
    }

    // Retrieve the Game object from C++ code
    mpa::Game game = convertJavaGameGraphToCpp(env, thisObj);

    // Define structures to hold the results
    std::map<size_t, std::unordered_set<size_t>> unsafeEdges;
    std::map<size_t, std::unordered_set<size_t>> coliveEdgeSet;
    std::vector<std::map<size_t, std::unordered_set<size_t>>> liveGroupSet;

    // Call the strategy template function from the Game class
    auto result = game.find_strategy_template_parity(unsafeEdges, coliveEdgeSet, liveGroupSet);

    // Convert C++ results back into Java objects

    // unsafeEdges -> unsafeEdgesMap
    for (const auto& pair : unsafeEdges) {
        jint key = static_cast<jint>(pair.first);
        jobject set = env->NewObject(env->FindClass("java/util/HashSet"), env->GetMethodID(env->FindClass("java/util/HashSet"), "<init>", "()V"));
        for (const auto& edge : pair.second) {
            jobject element = env->NewObject(env->FindClass("java/lang/Integer"), env->GetMethodID(env->FindClass("java/lang/Integer"), "<init>", "(I)V"), static_cast<jint>(edge));
            env->CallBooleanMethod(set, env->GetMethodID(env->FindClass("java/util/HashSet"), "add", "(Ljava/lang/Object;)Z"), element);
        }
        env->CallObjectMethod(unsafeEdgesMap, env->GetMethodID(env->FindClass("java/util/HashMap"), "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), key, set);
    }

    // Similar conversion for coliveEdgeSet and liveGroupSet
    // (This involves filling the Java maps and lists from the C++ data structures)

    // coliveEdgeSet -> coliveEdgeSetMap
    jclass hashMapClass = env->FindClass("java/util/HashMap");
    jclass hashSetClass = env->FindClass("java/util/HashSet");
    jmethodID hashMapPutMethod = env->GetMethodID(hashMapClass, "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
    jmethodID hashSetAddMethod = env->GetMethodID(hashSetClass, "add", "(Ljava/lang/Object;)Z");

    jmethodID hashSetConstructor = env->GetMethodID(hashSetClass, "<init>", "()V");

    for (const auto& pair : coliveEdgeSet) {
        jint key = static_cast<jint>(pair.first);

        // Create a new Java HashSet for this entry's value
        jobject hashSet = env->NewObject(hashSetClass, hashSetConstructor);

        for (const auto& value : pair.second) {
            jobject element = env->NewObject(env->FindClass("java/lang/Integer"),
                                             env->GetMethodID(env->FindClass("java/lang/Integer"), "<init>", "(I)V"),
                                             static_cast<jint>(value));
            env->CallBooleanMethod(hashSet, hashSetAddMethod, element);
        }

        jobject mapKey = env->NewObject(env->FindClass("java/lang/Integer"),
                                        env->GetMethodID(env->FindClass("java/lang/Integer"), "<init>", "(I)V"),
                                        key);

        // Add key-value pair to the Java HashMap
        env->CallObjectMethod(coliveEdgeSetMap, hashMapPutMethod, mapKey, hashSet);
    }


    // liveGroupSet -> liveGroupSetList
    jclass arrayListClass = env->FindClass("java/util/ArrayList");
//    jclass hashMapClass = env->FindClass("java/util/HashMap");
//    jclass hashSetClass = env->FindClass("java/util/HashSet");

    jmethodID arrayListAddMethod = env->GetMethodID(arrayListClass, "add", "(Ljava/lang/Object;)Z");
//    jmethodID hashMapPutMethod = env->GetMethodID(hashMapClass, "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
//    jmethodID hashSetAddMethod = env->GetMethodID(hashSetClass, "add", "(Ljava/lang/Object;)Z");

    jmethodID hashMapConstructor = env->GetMethodID(hashMapClass, "<init>", "()V");
//    jmethodID hashSetConstructor = env->GetMethodID(hashSetClass, "<init>", "()V");

    for (const auto& map : liveGroupSet) {
        // Create a new Java HashMap
        jobject javaHashMap = env->NewObject(hashMapClass, hashMapConstructor);

        for (const auto& pair : map) {
            jint key = static_cast<jint>(pair.first);

            // Create a new Java HashSet
            jobject javaHashSet = env->NewObject(hashSetClass, hashSetConstructor);

            for (const auto& value : pair.second) {
                jobject element = env->NewObject(env->FindClass("java/lang/Integer"),
                                                 env->GetMethodID(env->FindClass("java/lang/Integer"), "<init>", "(I)V"),
                                                 static_cast<jint>(value));
                env->CallBooleanMethod(javaHashSet, hashSetAddMethod, element);
            }

            jobject mapKey = env->NewObject(env->FindClass("java/lang/Integer"),
                                            env->GetMethodID(env->FindClass("java/lang/Integer"), "<init>", "(I)V"),
                                            key);

            env->CallObjectMethod(javaHashMap, hashMapPutMethod, mapKey, javaHashSet);
        }

        // Add the Java HashMap to the ArrayList
        env->CallBooleanMethod(liveGroupSetList, arrayListAddMethod, javaHashMap);
    }
}
