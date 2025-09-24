package r5a08.tp1;
import org.junit.jupiter.api.Test;
import static  org.assertj.core.api.Assertions.*;

public class UserGreatingTest {
    @Test
    public void when_ido_basic_test_for_name(){
        UserGreating nom1 = new UserGreating();
        String resultat = nom1.formatGreeting("yannel");
        assertThat(resultat).isEqualTo("Bonjour yannel");

    }

    @Test
    public void when_iuse_name_null(){
        UserGreating nom1 = new UserGreating();
        assertThatExceptionOfType(UserGreatingFailureException.class).isThrownBy(()->nom1.formatGreeting(""));

    }

    @Test
    public void when_iuse_name_bigthen10(){
        UserGreating nom1 = new UserGreating();
        assertThatExceptionOfType(UserGreatingFailureException.class).isThrownBy(()->nom1.formatGreeting("aaaagggggggga"));

    }

    @Test
    public void when_iuse_name_withspecialCarac(){
        UserGreating nom1 = new UserGreating();
        assertThatExceptionOfType(UserGreatingFailureException.class).isThrownBy(()->nom1.formatGreeting("yannel@/"));

    }
}
