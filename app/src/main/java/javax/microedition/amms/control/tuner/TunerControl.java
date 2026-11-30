/*
 * Copyright 2020 Nikita Shakarun
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package javax.microedition.amms.control.tuner;

import javax.microedition.media.Control;
import javax.microedition.media.MediaException;

public interface TunerControl extends Control {
	int MONO = 1;
	int STEREO = 2;
	int AUTO = 3;
	String MODULATION_FM = "fm";
	String MODULATION_AM = "am";

	int getMinFreq(String modulation);

	int getMaxFreq(String modulation);

	int setFrequency(int freq, String modulation);

	int getFrequency();

	int seek(int startFreq, String modulation, boolean upwards) throws MediaException;

	boolean getSquelch();

	void setSquelch(boolean squelch) throws MediaException;

	String getModulation();

	int getSignalStrength() throws MediaException;

	int getStereoMode();

	void setStereoMode(int mode);

	int getNumberOfPresets();

	void usePreset(int preset);

	void setPreset(int preset);

	void setPreset(int preset, int freq, String mod, int stereoMode);

	int getPresetFrequency(int preset);

	String getPresetModulation(int preset);

	int getPresetStereoMode(int preset) throws MediaException;

	String getPresetName(int preset);

	void setPresetName(int preset, String name);
}
