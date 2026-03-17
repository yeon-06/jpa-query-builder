package persistence.study;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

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

    @Test
    @DisplayName("@PrintView 애노테이션 메서드 실행")
    void testAnnotationMethodRun() throws Exception {

        /**
         * @PrintView 어노테이션이 설정되어 있는 메서드를 자동으로 찾아서 실행한다.
         *
         * 어노테이션 기반의 조건부 실행 로직을 구현한다:
         *
         * 모든 메서드를 순회하며 어노테이션 존재 여부를 검사한다
         * @PrintView가 붙어있으면 해당 메서드를 실행한다
         * 메서드 이름이 아닌 어노테이션으로 실행 여부를 판단한다
         * ReflectionTest 클래스에 다음 테스트 메서드를 추가합니다
         */

        // 여기에 코드 작성

        Car car = new Car("이건미니카", 7000000);
        Method[] methods = car.getClass().getDeclaredMethods();

        for (Method method: methods) {
            if (method.isAnnotationPresent(PrintView.class)) {
                method.invoke(car);
            }
        }
    }

    @Test
    @DisplayName("private 필드에 값 할당")
    void privateFieldAccess() throws Exception {
        /**
         * Field 객체를 통해 특정 필드를 찾는다 - name, price
         * setAccessible(true)로 접근 제어를 우회한다
         * field.set()으로 값을 할당한다
         * getter 메서드로 값이 정상 할당되었는지 검증한다
         */
        var car = new Car("이건미니카", 7000000);
        var carClass = car.getClass();
        Field nameField = carClass.getDeclaredField("name");
        nameField.setAccessible(true);
        nameField.set(car, "이건포르쉐");

        Field priceField = carClass.getDeclaredField("price");
        priceField.setAccessible(true);
        priceField.set(car, 15000000);

        assertEquals(car.getName(), "이건포르쉐");
        assertEquals(car.getPrice(), 15000000);
    }

    @Test
    @DisplayName("인자를 가진 생성자의 인스턴스 생성")
    void constructorWithArgs() throws Exception {

        /**
         * Car 클래스의 Car(String name, int price) 생성자를 Reflection으로 찾아서 인스턴스를 생성한다.
         *
         * 파라미터가 있는 생성자를 동적으로 호출하는 방법을 구현한다:
         *
         * 원하는 파라미터 타입의 생성자를 찾는다
         * 생성자에 인자를 전달하여 인스턴스를 생성한다
         * 생성된 인스턴스의 필드 값을 검증한다
         * ReflectionTest 클래스에 다음 테스트 메서드를 추가합니다
         */
        Class<Car> carClass = Car.class;

        // 여기에 코드 작성
        Constructor<?>[] constructors = carClass.getDeclaredConstructors();
        String name = "이건포르쉐";
        int price = 15000000;

        for (Constructor constructor : constructors) {
            List<Class> arr = List.of(constructor.getParameterTypes());
            if (arr.contains(String.class) && arr.contains(int.class)) {
                Car car = (Car) constructor.newInstance(name, price);

                assertEquals(car.getName(), name);
                assertEquals(car.getPrice(), price);
            }
        }
    }

}

