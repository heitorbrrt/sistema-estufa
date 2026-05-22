public class Estufa {
    boolean ventiladortst = true;

    public void monitorar(double temp){
        // verifica se os dados emitidos são possíveis e reais
        if(temp > 150 || temp < -50){
            throw new LeituraIncX("A leitura do sensor falhou, os dados atuais são inválidos");
        }try{ // verifica se a temperatura atende as necessidades, se não, liga o ventilador, se o ventilador não respodner, emite aviso
            if(temp > 35){
                if (!ventiladortst) {
                    throw new AtuatorFailX("O ventilador não respondeu aos comandos");
                }else {
                    System.out.println("A temperatura excede o recomendado");
                    System.out.println("O ventilador foi acionado com sucesso para resfriar a estufa");
                }
            }
        }catch (AtuatorFailX e){
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("[LOG] OPERAÇÃO DE MONITORAMENTO FINALIZADA E REGISTRADADA");
        }
    }
 }
