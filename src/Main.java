import br.com.dio.desafio.dominio.Conteudo;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso = new Curso();
        curso.setTitulo("curso java");
        curso.setDescricao("descriçao curso java");
        curso.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("curso js");
        curso2.setDescricao("descriçao curso js");
        curso2.setCargaHoraria(4);

        Conteudo conteudo = new Curso();
        Conteudo conteudo1;
        conteudo1 = new Mentoria() {
            @Override
            public double calcularXp() {
                return 0;
            }
        };
        {


            Mentoria mentoria = new Mentoria() {
                @Override
                public double calcularXp() {
                    return XP_PADRAO + 20d;
                }
            };
            mentoria.setTitulo("mentoria de java");
            mentoria.setDescricao("descriçao mentoria");
            mentoria.setData(LocalDate.now());


            System.out.println(curso);
            System.out.println(curso2);
            System.out.println(mentoria);


        }


    }

    