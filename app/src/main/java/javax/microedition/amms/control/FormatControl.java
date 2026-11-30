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

package javax.microedition.amms.control;

import javax.microedition.media.Control;
import javax.microedition.media.MediaException;

public interface FormatControl extends Control {
	int METADATA_NOT_SUPPORTED = 0;
	int METADATA_SUPPORTED_FIXED_KEYS = 1;
	int METADATA_SUPPORTED_FREE_KEYS = 2;
	String PARAM_BITRATE = "bitrate";
	String PARAM_BITRATE_TYPE = "bitrate type";
	String PARAM_SAMPLERATE = "sample rate";
	String PARAM_FRAMERATE = "frame rate";
	String PARAM_QUALITY = "quality";
	String PARAM_VERSION_TYPE = "version type";

	String[] getSupportedFormats();

	String[] getSupportedStrParameters();

	String[] getSupportedIntParameters();

	String[] getSupportedStrParameterValues(String parameter);

	int[] getSupportedIntParameterRange(String parameter);

	void setFormat(String format);

	String getFormat();

	int setParameter(String parameter, int value);

	void setParameter(String parameter, String value);

	String getStrParameterValue(String parameter);

	int getIntParameterValue(String parameter);

	int getEstimatedBitRate() throws MediaException;

	void setMetadata(String key, String value) throws MediaException;

	String[] getSupportedMetadataKeys();

	int getMetadataSupportMode();

	void setMetadataOverride(boolean override);

	boolean getMetadataOverride();
}
