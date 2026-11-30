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

package javax.microedition.amms.control.camera;

import javax.microedition.media.Control;
import javax.microedition.media.MediaException;

public interface ExposureControl extends Control {
	int[] getSupportedFStops();

	int getFStop();

	void setFStop(int aperture) throws MediaException;

	int getMinExposureTime();

	int getMaxExposureTime();

	int getExposureTime();

	int setExposureTime(int time) throws MediaException;

	int[] getSupportedISOs();

	int getISO();

	void setISO(int iso) throws MediaException;

	int[] getSupportedExposureCompensations();

	int getExposureCompensation();

	void setExposureCompensation(int ec) throws MediaException;

	int getExposureValue();

	String[] getSupportedLightMeterings();

	void setLightMetering(String metering);

	String getLightMetering();
}
