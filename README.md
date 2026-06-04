# java prueba test unitario + mockito

---

## Contexto

Se trata de resolver una ecuación de primer grado del tipo: ax + b = c, donde a, b y c son números enteros. Por lo tanto la solución a dicha ecuación es x = (c - b) / a
En el código "a" lo llamamos parte1, "b" lo llamamos parte2, "+" o "-" es el operador y "c" es la parte3.

---

## Requerimientos

Usar JUnit4 y Mockito: https://blog.softtek.com/es/testing-unitario

---

## Aclaraciones

El proyecto tienes 2 clases:
_ EcuacionPrimerGrado con el método que tiene la fórmula para resolver la ecuación.
_ Parseador, que se encarga de realizar el parseo de la cadena con la ecuación.

## Resolucion

Despues de crear las clases Java en el proyecto, creamos en la parte test/java... la clase ParseadorTest.java como un test unitario. Para correrlo existe una opción de: Run Tests ya que cada método fue anotado como @Test.
Luego, se hace test de integración donde se verifica la interacción del componente EcuacionPrimerGrado y el Parseador. Los test comprueban que el resultado final de la ecuación es correcto.
Para usar dobles, utilizamos la libreria Mockito creando la clase EcuacionPrimerGradoMockitoTest. Con @InjectMocks establecemos el objeto sobre el cual se realizará la inyección de los objetos marcados con @Mock, es necesario inicializar estos mocks con MockitoAnnotations.initMocks(this); en un método de inicialización con @Before. Para establecer comportamientos del mock Parseador se utiliza when, antes de realizar la ejecución del test
