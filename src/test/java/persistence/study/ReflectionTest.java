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

    @Test
    @DisplayName("test로 시작하는 메서드 실행")
    void testMethodRun() throws Exception {
        /**
         * 모든 메서드를 순회하며 이름을 검사한다
         * 이름이 "test"로 시작하면 해당 메서드를 실행한다
         * 실행 결과를 로그로 출력한다
         */
        Car car = new Car("이건미니카", 7000000);
        Method[] methods = car.getClass().getDeclaredMethods();
        for(Method method : methods) {
            if (method.getName().startsWith("test")) {
                var result = method.invoke(car);
                logger.debug("Method: " + method.getName() + " -> Result: " + result);
            }
        }
//        Method: testGetName() -> Result: test : null
//        Method: testGetPrice() -> Result: test : 0
    }
}

