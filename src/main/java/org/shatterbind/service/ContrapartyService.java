package org.shatterbind.service;

import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import jakarta.enterprise.context.ApplicationScoped;
import org.shatterbind.model.Contraparty;

import java.io.InputStream;
import java.util.List;

@ApplicationScoped
public class ContrapartyService {

        public List<Contraparty> parseCsv(final InputStream is) throws Exception {
            final var mapper = new CsvMapper();
            final var schema = CsvSchema.emptySchema()
                    .withHeader()
                    .withColumnSeparator(';');

            try (MappingIterator<Contraparty> it = mapper.readerFor(Contraparty.class)
                    .with(schema)
                    .readValues(is)) {
                return it.readAll();
            }
        }
}