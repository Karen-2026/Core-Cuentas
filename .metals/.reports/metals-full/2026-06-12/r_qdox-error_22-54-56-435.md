error id: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core%20Cuentas/Aplicacion.java
file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core%20Cuentas/Aplicacion.java
### com.thoughtworks.qdox.parser.ParseException: syntax error @[5,1]

error in qdox parser
file content:
```java
offset: 81
uri: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core%20Cuentas/Aplicacion.java
text:
```scala
import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {
 @@   public static void main(String[] args) {
        // Instancias de persona
        Persona antonio = new Persona ("Antonio", 28);
        Persona martina = new Persona ("Martina", 32);
        Persona ismael = new Persona ("Ismael", 38);
    
         /* Instancias de cuenta bancaria
         CuentaBancaria cuentaAntonio = new CuentaBancaria(325, antonio);
         CuentaBancaria cuentaMartina = new CuentaBancaria(60, martina);
         CuentaBancaria cuentaIsmael = new CuentaBancaria(184, ismael);
    
        // Movimientos de la cuenta de Antonio
        System.out.println("\nMovimientos de la cuenta de Antonio");
        cuentaAntonio.depositar(35);
        System.out.println("Saldo de la cuenta: " + cuentaAntonio.getSaldo());
        cuentaAntonio.retirar(200);
        System.out.println("Saldo de la cuenta: " + cuentaAntonio.getSaldo());

         // Movimientos de la cuenta de Martina
        System.out.println("\nMovimientos de la cuenta de Martina");
        cuentaAntonio.depositar(110);
        System.out.println("Saldo de la cuenta: " + cuentaMartina.getSaldo());
        cuentaAntonio.retirar(70);
        System.out.println("Saldo de la cuenta: " + cuentaMartina.getSaldo());

           // Movimientos de la cuenta de Ismael
        System.out.println("\nMovimientos de la cuenta de Ismael");
        cuentaAntonio.depositar(116);
        System.out.println("Saldo de la cuenta: " + cuentaIsmael.getSaldo());
        cuentaAntonio.retirar(400);
        System.out.println("Saldo de la cuenta: " + cuentaIsmael.getSaldo());

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}

```

```



#### Error stacktrace:

```
com.thoughtworks.qdox.parser.impl.Parser.yyerror(Parser.java:2025)
	com.thoughtworks.qdox.parser.impl.Parser.yyparse(Parser.java:2147)
	com.thoughtworks.qdox.parser.impl.Parser.parse(Parser.java:2006)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:232)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:190)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:94)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:89)
	com.thoughtworks.qdox.library.SortedClassLibraryBuilder.addSource(SortedClassLibraryBuilder.java:162)
	com.thoughtworks.qdox.JavaProjectBuilder.addSource(JavaProjectBuilder.java:174)
	scala.meta.internal.mtags.JavaMtags.indexRoot(JavaMtags.scala:49)
	scala.meta.internal.metals.SemanticdbDefinition$.foreachWithReturnMtags(SemanticdbDefinition.scala:99)
	scala.meta.internal.metals.Indexer.indexSourceFile(Indexer.scala:560)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3(Indexer.scala:691)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3$adapted(Indexer.scala:688)
	scala.collection.IterableOnceOps.foreach(IterableOnce.scala:630)
	scala.collection.IterableOnceOps.foreach$(IterableOnce.scala:628)
	scala.collection.AbstractIterator.foreach(Iterator.scala:1313)
	scala.meta.internal.metals.Indexer.reindexWorkspaceSources(Indexer.scala:688)
	scala.meta.internal.metals.MetalsLspService.$anonfun$onChange$2(MetalsLspService.scala:940)
	scala.runtime.java8.JFunction0$mcV$sp.apply(JFunction0$mcV$sp.scala:18)
	scala.concurrent.Future$.$anonfun$apply$1(Future.scala:691)
	scala.concurrent.impl.Promise$Transformation.run(Promise.scala:500)
	java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	java.base/java.lang.Thread.run(Thread.java:842)
```
#### Short summary: 

QDox parse error in file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core%20Cuentas/Aplicacion.java