import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;

public @interface demo999 {
@Retention(RetentionPolicy.RUNTIME)
@Target({TYPE, METHOD,PARAMETER})
public @interface Test {
    String[] value() default "hello world";
}
}
