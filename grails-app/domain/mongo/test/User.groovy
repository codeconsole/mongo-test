package mongo.test

import grails.gorm.annotation.AutoTimestamp

class User {

    String name

    Date dateCreated
    Date lastUpdated

    @AutoTimestamp(AutoTimestamp.EventType.CREATED) Date created
    @AutoTimestamp Date modified

    static constraints = {
        created nullable: true, display: false
        modified nullable: true, display: false
    }

     static mapping = {
        table '`user`' 
    }
}
