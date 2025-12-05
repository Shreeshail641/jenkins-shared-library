package org.company.utils
class Helper implements Serializable {
    def steps
    Helper(steps) { this.steps = steps }
    def echoAndReturn(msg) { steps.echo "[Helper] ${msg}"; return msg }
}
