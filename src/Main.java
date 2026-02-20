import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        // BUILDER: crear plantilla base
        Certificate template = new Certificate.Builder()
                .institution("UCC")
                .title("Constancia de Asistencia")
                .bodyTemplate("Se certifica que {NAME}, identificado con {ID}, del programa {PROGRAM}, "
                        + "cumplió con la asistencia requerida. Fecha de emisión: {DATE}.")
                .studentName("PLANTILLA")
                .studentId("PLANTILLA")
                .program("PLANTILLA")
                .issueDate(LocalDate.now())
                .build();

        // PROTOTYPE: clonar y personalizar
        Certificate c1 = template.copy().toBuilder()
                .studentName("Alejandro Pérez")
                .studentId("1002345678")
                .program("Ingeniería de Software")
                .build();

        Certificate c2 = template.copy().toBuilder()
                .studentName("María Gómez")
                .studentId("1009876543")
                .program("Ingenieria de software")
                .issueDate(LocalDate.of(2026, 2, 20))
                .build();

        System.out.println("=== CERTIFICADO 1 ===\n" + c1.render());
        System.out.println("=== CERTIFICADO 2 ===\n" + c2.render());
    }
}