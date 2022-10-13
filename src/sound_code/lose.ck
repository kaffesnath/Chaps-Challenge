SinOsc osc => ADSR env => JCRev verb => dac;

(20::ms, 2000::ms, 0.5, 200::ms) => env.set;
env.gain(0.2);

verb.mix(0.1);

float notes[];

[329.63, 329.63, 329.63, 369.99, 329.63, 293.66, 246.94, 246.94, 246.94, 246.94] @=> notes;

for(0 => int i; i < notes.cap(); i++){
    notes[i] => osc.freq;
    env.keyOn();
    200::ms => now;
    env.keyOff();
}

1000::ms => now;
