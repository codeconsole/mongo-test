package mongo.test

import grails.boot.GrailsApp
import grails.boot.config.GrailsAutoConfiguration
import groovy.transform.CompileStatic
import org.testcontainers.containers.MongoDBContainer
import org.testcontainers.utility.DockerImageName

@CompileStatic
class Application extends GrailsAutoConfiguration {

    static MongoDBContainer mongoDBContainer

    static void main(String[] args) {
        // Start MongoDB testcontainer before app initialization
        if (System.getProperty('grails.env') in ['development', 'test', null]) {
            mongoDBContainer = new MongoDBContainer(DockerImageName.parse("mongo:7.0"))
            mongoDBContainer.start()

            // Set system properties before GORM initializes
            System.setProperty("grails.mongodb.host", mongoDBContainer.host)
            System.setProperty("grails.mongodb.port", mongoDBContainer.firstMappedPort.toString())

            println "MongoDB Testcontainer started at ${mongoDBContainer.host}:${mongoDBContainer.firstMappedPort}"

            // Add shutdown hook to stop container
            Runtime.runtime.addShutdownHook(new Thread({
                mongoDBContainer.stop()
                println "MongoDB Testcontainer stopped"
            }))
        }

        GrailsApp.run(Application, args)
    }
}