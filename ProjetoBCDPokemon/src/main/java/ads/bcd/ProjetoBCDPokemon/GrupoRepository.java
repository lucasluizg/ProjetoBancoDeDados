package ads.bcd.ProjetoBCDPokemon;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface GrupoRepository extends CrudRepository<Grupo, Integer> {

    Optional<Grupo> findByNomeIgnoreCase(String nome);

    // Nota: Mudado para 'g.Nome' para bater com o VARCHAR(45) do seu SQL
    @Query(value = "SELECT g.Nome, SUM(c.vitoriasAtuais) as total_vitorias FROM Grupo g " +
                   "JOIN Especie e ON e.idGrupo = g.idGrupo " +
                   "JOIN Carta c ON c.idEspecie = e.idEspecie " +
                   "GROUP BY g.idGrupo " +
                   "ORDER BY total_vitorias DESC LIMIT 1", nativeQuery = true)
    List<Object[]> findGrupoComMaiorTaxaDeVitorias();
}