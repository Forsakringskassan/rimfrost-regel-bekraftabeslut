package se.fk.github.bekraftabeslut;

import io.quarkus.test.common.QuarkusTestResource;
import io.quarkus.test.junit.QuarkusTest;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import se.fk.rimfrost.framework.regel.manuell.base.AbstractRegelManuellTest;

import static se.fk.github.bekraftabeslut.BekraftaBeslutRestMock.sendGetBekraftaBeslut;

@QuarkusTest
@QuarkusTestResource.List(
{
      @QuarkusTestResource(WireMockBekraftaBeslut.class)
})
public class BekraftaBeslutGetDataTest extends AbstractRegelManuellTest
{
   @ParameterizedTest
   @CsvSource(
   {
         "5367f6b8-cc4a-11f0-8de9-199901011234"
   })
   void get_data_should_contain_handlaggning_id(String handlaggningId)
   {
      regelKafkaConnector.sendRegelRequest(WireMockBekraftaBeslut.getWireMockServer().baseUrl(), handlaggningId);
      waitForRegelManuellReady(handlaggningId);
      var getDataResponse = sendGetBekraftaBeslut(handlaggningId);
      Assertions.assertEquals(handlaggningId, getDataResponse.getHandlaggningId().toString());
   }

   @ParameterizedTest
   @CsvSource(
   {
         "5367f6b8-cc4a-11f0-8de9-199901011234"
   })
   void get_data_should_contain_ersattningar(String handlaggningId)
   {
      regelKafkaConnector.sendRegelRequest(WireMockBekraftaBeslut.getWireMockServer().baseUrl(), handlaggningId);
      waitForRegelManuellReady(handlaggningId);
      var getDataResponse = sendGetBekraftaBeslut(handlaggningId);
      Assertions.assertEquals(1, getDataResponse.getErsattning().size());
      Assertions.assertEquals(BekraftaBeslutTestData.ERSATTNINGSID,
            getDataResponse.getErsattning().getFirst().getErsattningId().toString());
      Assertions.assertEquals(BekraftaBeslutTestData.ERSATTNINGSTYP,
            getDataResponse.getErsattning().getFirst().getErsattningstyp());
   }

   @ParameterizedTest
   @CsvSource(
   {
         "5367f6b8-cc4a-11f0-8de9-199901011234"
   })
   void get_data_should_contain_kund(String handlaggningId)
   {
      regelKafkaConnector.sendRegelRequest(WireMockBekraftaBeslut.getWireMockServer().baseUrl(), handlaggningId);
      waitForRegelManuellReady(handlaggningId);
      var getDataResponse = sendGetBekraftaBeslut(handlaggningId);
      Assertions.assertEquals(BekraftaBeslutTestData.KUND_FORNAMN, getDataResponse.getKund().getFornamn());
      Assertions.assertEquals(BekraftaBeslutTestData.KUND_EFTERNAMN, getDataResponse.getKund().getEfternamn());
   }
}
