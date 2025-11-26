package ru.vyarus.guice.persist.orient.examples

import com.orientechnologies.orient.core.config.OGlobalConfiguration
import spock.lang.Specification


/**
 * @author Vyacheslav Rusakov
 * @since 09.06.2016
 */
class InMemAppTest extends Specification {

    def "Check app correct"() {

        when: "running sample"
        OGlobalConfiguration.SCRIPT_POLYGLOT_USE_GRAAL.setValue(false)
        InMemoryDbApp.main()

        then: "no exception"
        true
    }
}