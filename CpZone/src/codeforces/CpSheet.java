package codeforces;//package codeforces;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Scanner;
//import java.util.Stack;
//
//public class CpSheet {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        String[] str = new String[n];
//        int i = 0;
//        while (sc.hasNextLine() && i < n) {
//            String line = sc.nextLine();
//            if (line.isEmpty()) {
//                continue;
//            }
//            str[i++] = line;
//            if (i == n) break;
//        }
//        List<String> stack = new ArrayList<String>();
//        stack.add("/");
//        for (String s : str) {
//            if (s.equals("pwd")) {
//                printArray(stack);
//                continue;
//            }
//            if (s.startsWith("cd")) {
//                s = s.substring(2).trim();
//            }
//            if (s.startsWith("/")) {
//                stack.clear();
//                String[] split = s.split("/");
//                for (String str1 : split) {
//                    stack.add(str1 + "/");
//                }
//            } else {
//                String[] split = s.split("/");
//                for (String str1 : split) {
//                    if (str1.equals("..")) {
//                        stack.remove(stack.size() - 1);
//                    } else {
//                        stack.add(str1 + "/");
//                    }
//                }
//            }
//        }
//    }
//
//    private static void printArray(List<String> arr) {
//        String str = "";
//        for (String s : arr) {
//            str += s;
//        }
//        System.out.println(str);
//    }
//}


//
//package codeforces;
//
//import java.util.*;
//
//public class CpSheet {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = Integer.parseInt(sc.nextLine());
//        List<String> path = new ArrayList<>();
//
//        for (int i = 0; i < n; i++) {
//            String line = sc.nextLine().trim();
//
//            if (line.equals("pwd")) {
//                printPath(path);
//            } else if (line.startsWith("cd ")) {
//                String dir = line.substring(3);
//                changeDirectory(path, dir);
//            }
//        }
//    }
//
//    private static void changeDirectory(List<String> path, String dir) {
//        if (dir.startsWith("/")) {
//            path.clear();  // absolute path
//        }
//
//        String[] parts = dir.split("/");
//
//        for (String part : parts) {
//            if (part.equals("") || part.equals(".")) {
//                continue; // skip empty or current directory
//            } else if (part.equals("..")) {
//                if (!path.isEmpty()) {
//                    path.remove(path.size() - 1);
//                }
//            } else {
//                path.add(part);
//            }
//        }
//    }
//
//    private static void printPath(List<String> path) {
//        StringBuilder sb = new StringBuilder();
//        sb.append("/");
//        for (String dir : path) {
//            sb.append(dir).append("/");
//        }
//        System.out.println(sb.toString());
//    }
//}


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class CpSheet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] str = new String[n];
        int i = 0;
        while (sc.hasNextLine() && i < n) {
            String line = sc.nextLine();
            if (line.isEmpty()) {
                continue;
            }
            str[i++] = line;
            if (i == n) break;
        }
        List<String> stack = new ArrayList<String>();
        for (String s : str) {
            if (s.equals("pwd")) {
                printPath(stack);
                continue;
            }
            if (s.startsWith("cd")) {
                s = s.substring(2).trim();
            }
            if (s.startsWith("/")) {
                stack.clear();
                String[] split = s.split("/");
                for (String str1 : split) {
                    if (!str1.isEmpty())
                        stack.add(str1);
                }
            } else {
                String[] split = s.split("/");
                for (String str1 : split) {
                    if (!str1.isEmpty()) {
                        if (str1.equals("..")) {
                            stack.remove(stack.size() - 1);
                        } else {
                            stack.add(str1);
                        }
                    }
                }
            }
        }
    }

    private static void printPath(List<String> path) {
        StringBuilder sb = new StringBuilder();
        sb.append("/");
        for (String dir : path) {
            sb.append(dir).append("/");
        }
        System.out.println(sb.toString());
    }
}

