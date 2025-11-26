package ru.vyarus.guice.persist.orient.examples

import com.orientechnologies.orient.core.config.OGlobalConfiguration
import spock.lang.Specification


/**
 * @author Vyacheslav Rusakov
 * @since 14.06.2016
 */
class GraphDemoAppTest extends Specification {

    def "Check app correct"() {

        when: "running sample"
        OGlobalConfiguration.SCRIPT_POLYGLOT_USE_GRAAL.setValue(false)
        GraphDemoApp.main()

        then: "no exception"
        true
    }
}