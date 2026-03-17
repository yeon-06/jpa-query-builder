package persistence.study;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReflectionTest {
    private static final Logger logger = LoggerFactory.getLogger(ReflectionTest.class);

    @Test
    @DisplayName("Car 객체 정보 가져오기")
    void showClass() {
        Class<Car> carClass = Car.class;
        logger.debug(carClass.getName());

        // 여기에 코드 작성

        Field[] fields = carClass.getDeclaredFields();

        logger.debug(Arrays.stream(fields).count() + "개의 필드가 있습니다.");

        for (Field field : fields) {
            logger.debug("Field: " + field.getName() + "(" + field.getType() + ")");
        }

        Constructor<?>[] constructors = carClass.getConstructors();


        for (Constructor constructor : constructors) {
            List<String> list = Arrays.stream(constructor.getParameterTypes())
                    .map(clazz -> clazz.toString())
                    .toList();
            String join = String.join(",", list);

            logger.debug("constructor: " + constructor.getDeclaringClass().getSimpleName()
                    + "("
                    + join
                    + ")");
        }


        Method[] methods = carClass.getDeclaredMethods();

        for (Method method : methods) {
            logger.debug("Method: " + method.getName() + " -> " + method.getReturnType());
        }
    }


}

