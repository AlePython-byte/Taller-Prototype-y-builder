import java.time.LocalDate;
import java.util.Objects;

public final class Certificate {

    private final String institution;
    private final String title;
    private final String bodyTemplate; // {NAME} {ID} {PROGRAM} {DATE}

    private final String studentName;
    private final String studentId;
    private final String program;
    private final LocalDate issueDate;

    private Certificate(Builder b) {
        this.institution = Objects.requireNonNull(b.institution, "institution");
        this.title = Objects.requireNonNull(b.title, "title");
        this.bodyTemplate = Objects.requireNonNull(b.bodyTemplate, "bodyTemplate");

        this.studentName = Objects.requireNonNull(b.studentName, "studentName");
        this.studentId = Objects.requireNonNull(b.studentId, "studentId");
        this.program = Objects.requireNonNull(b.program, "program");
        this.issueDate = Objects.requireNonNull(b.issueDate, "issueDate");

        validate();
    }

    private void validate() {
        if (institution.isBlank()) throw new IllegalArgumentException("institution vacía");
        if (title.isBlank()) throw new IllegalArgumentException("title vacío");
        if (studentName.isBlank()) throw new IllegalArgumentException("studentName vacío");
        if (studentId.isBlank()) throw new IllegalArgumentException("studentId vacío");
    }

    // --- PROTOTYPE (clonación) ---
    public Certificate copy() {
        return new Builder()
                .institution(this.institution)
                .title(this.title)
                .bodyTemplate(this.bodyTemplate)
                .studentName(this.studentName)
                .studentId(this.studentId)
                .program(this.program)
                .issueDate(this.issueDate)
                .build();
    }

    public Builder toBuilder() {
        return new Builder()
                .institution(this.institution)
                .title(this.title)
                .bodyTemplate(this.bodyTemplate)
                .studentName(this.studentName)
                .studentId(this.studentId)
                .program(this.program)
                .issueDate(this.issueDate);
    }

    public String render() {
        String body = bodyTemplate
                .replace("{NAME}", studentName)
                .replace("{ID}", studentId)
                .replace("{PROGRAM}", program)
                .replace("{DATE}", issueDate.toString());

        return institution + "\n"
                + title + "\n\n"
                + body + "\n";
    }

    // BUILDER
    public static final class Builder {
        private String institution;
        private String title;
        private String bodyTemplate;

        private String studentName = "N/A";
        private String studentId = "N/A";
        private String program = "N/A";
        private LocalDate issueDate = LocalDate.now();

        public Builder institution(String v) { this.institution = v; return this; }
        public Builder title(String v) { this.title = v; return this; }
        public Builder bodyTemplate(String v) { this.bodyTemplate = v; return this; }

        public Builder studentName(String v) { this.studentName = v; return this; }
        public Builder studentId(String v) { this.studentId = v; return this; }
        public Builder program(String v) { this.program = v; return this; }
        public Builder issueDate(LocalDate v) { this.issueDate = v; return this; }

        public Certificate build() { return new Certificate(this); }
    }
}