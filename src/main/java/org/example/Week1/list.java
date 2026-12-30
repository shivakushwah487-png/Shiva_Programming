package org.example.Week1;

import java.util.ArrayList;
import java.util.List;

public class list{
public static void main(String[] args){
List<String> names = getNameList();
String name = "John Doe";
String list = "";
for (int i = 0; i < names.size(); i++) {
    if (names.get(i).equals(name)) {
        continue;
    }
    list += names.get(i);
}
System.out.println(list);

}

public static List<String> getNameList()
{
    List<String> l = new ArrayList<>();
    l.add("John Doe");
    l.add("Donald Trump");
    l.add("Rahul Gandhi");

    return l;

}
}
