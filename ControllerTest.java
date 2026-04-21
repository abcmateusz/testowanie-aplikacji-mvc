import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ControllerTest {

    @Test
    void powinienWywolacModelIWyswietlicWynik() {

        Model modelMock = mock(Model.class);
        View viewMock = mock(View.class);

        when(viewMock.getLiczbaText()).thenReturn("5");
        when(modelMock.obliczKwadrat(5)).thenReturn(25);

        Controller controller = new Controller(modelMock, viewMock);

        controller.oblicz();

        verify(modelMock).obliczKwadrat(5);
        verify(viewMock).setWynik("25");
    }

    @Test
    void powinienObsluzycBledneDane() {

        Model modelMock = mock(Model.class);
        View viewMock = mock(View.class);

        when(viewMock.getLiczbaText()).thenReturn("abc");

        Controller controller = new Controller(modelMock, viewMock);

        controller.oblicz();

        verify(viewMock).setWynik("podaj liczbe");
        verifyNoInteractions(modelMock);
    }
}