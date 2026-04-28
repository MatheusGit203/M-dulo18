import java.lang.reflect.AnnotatedElement;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

      Class<Tarefa> classe =  Tarefa.class;

        if(classe.isAnnotationPresent(Tabela.class)) {

            Tabela tabela = classe.getAnnotation(Tabela.class);

            System.out.println("Anotação:" +  " " + tabela.value());
        }






    }
}