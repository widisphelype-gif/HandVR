package com.handvr.app

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlin.math.atan2
import kotlin.math.sqrt

/**
 * Estimates tilt from gravity. Accelerometers cannot measure continuous yaw.
 */
class AccelerometerLookController(
    context: Context,
    private val onLookChanged: (pitchDegrees: Float, rollDegrees: Float) -> Unit
) : SensorEventListener {
    private val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val sensor = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    private val gravity = FloatArray(3)
    private var initialized = false
    private var baselinePitch = 0f
    private var baselineRoll = 0f
    private var pitchNow = 0f
    private var rollNow = 0f

    val isAvailable: Boolean get() = sensor != null

    fun start() {
        sensor?.let { manager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME) }
    }

    fun stop() = manager.unregisterListener(this)

    fun calibrate() {
        baselinePitch = pitchNow
        baselineRoll = rollNow
        onLookChanged(0f, 0f)
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type != Sensor.TYPE_ACCELEROMETER) return
        val alpha = 0.88f
        for (i in 0..2) {
            gravity[i] = if (!initialized) event.values[i]
            else alpha * gravity[i] + (1f - alpha) * event.values[i]
        }
        initialized = true

        pitchNow = Math.toDegrees(
            atan2(-gravity[1].toDouble(),
                sqrt((gravity[0] * gravity[0] + gravity[2] * gravity[2]).toDouble()))
        ).toFloat()
        rollNow = Math.toDegrees(
            atan2(gravity[0].toDouble(), gravity[2].toDouble())
        ).toFloat()

        onLookChanged(wrap(pitchNow - baselinePitch), wrap(rollNow - baselineRoll))
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

    private fun wrap(value: Float): Float {
        var angle = value
        while (angle > 180f) angle -= 360f
        while (angle < -180f) angle += 360f
        return angle
    }
}
