module com.greetings {

    requires com.utils;
}

//javac -d out --module-source-path . com.utils/module-info.java com.utils/com/utils/Utility.java com.greetings/module-info.java com.greetings/com/greetings/Main.java
//ava --module-path out -m com.greetings/com.greetings.Main
