import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        DateTimeFormatter fmt01 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmt02 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        DateTimeFormatter fmt03 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").withZone(ZoneId.systemDefault());

        LocalDate d01 = LocalDate.now();
        LocalDateTime d02 = LocalDateTime.now();
        Instant d03 = Instant.now();
        LocalDate d04 = LocalDate.parse("2023-01-07");
        LocalDateTime d05 = LocalDateTime.parse("2023-01-07T18:30:30");
        Instant d06 = Instant.parse("2023-01-07T18:30:30Z");
        Instant d07 = Instant.parse("2023-01-07T18:30:30-03:00");

        LocalDate d08 = LocalDate.parse("01/07/2023", fmt01);
        LocalDateTime d09 = LocalDateTime.parse("01/07/2023 18:30", fmt02);
        LocalDate d10 = LocalDate.of(2023, 07, 01);
        LocalDateTime d11 = LocalDateTime.of(2023, 07, 01, 18, 30);

        IO.println("d01 = " + d01.toString());
        IO.println("d02 = " + d02.toString());
        IO.println("d03 = " + d03.toString());
        IO.println("d04 = " + d04.toString());
        IO.println("d05 = " + d05.toString());
        IO.println("d06 = " + d06.toString());
        IO.println("d07 = " + d07.toString());
        //digitando a data do modo desejado, mas imprimindo no formato ISO 8601
        IO.println("d08 = " + d08.toString());
        IO.println("d09 = " + d09.toString());
        IO.println("d10 = " + d10.toString());
        IO.println("d11 = " + d11.toString());


        IO.println();
        IO.println();
        //digitando e imprimindo a data no formato desejado utilizando o fmt01 passando
        //como argumento o objeto DateTimeFormatter
        IO.println("d04 = " + d04.format(fmt01));
        IO.println("d04 = " + fmt01.format(d04));

        IO.println();

        IO.println("d05 = " + d05.format(fmt01));
        IO.println("d05 = " + d05.format(fmt02));

        IO.println();

        IO.println("d06 = " + fmt03.format(d06));


    }
}