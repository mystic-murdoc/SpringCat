import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld bean =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(bean.getMessage());

        HelloWorld bean2nd =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(bean2nd.getMessage());

        System.out.println(bean == bean2nd);

        Cat catBean =
                (Cat) applicationContext.getBean("cat");
        System.out.println(catBean.getMessage());

        Cat catBean2nd =
                (Cat) applicationContext.getBean("cat");
        System.out.println(catBean2nd.getMessage());

        System.out.println(catBean == catBean2nd);
    }
}