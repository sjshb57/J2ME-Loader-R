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

import java.util.Date;

import javax.microedition.media.MediaException;

public interface RDSControl extends javax.microedition.media.Control {
	String RDS_NEW_DATA = "RDS_NEW_DATA";
	String RDS_NEW_ALARM = "RDS_ALARM";
	String RADIO_CHANGED = "radio_changed";

	boolean isRDSSignal();

	String getPS();

	String getRT();

	short getPTY();

	String getPTYString(boolean longer);

	short getPI();

	int[] getFreqsByPTY(short PTY);

	int[][] getFreqsByTA(boolean TA);

	String[] getPSByPTY(short PTY);

	String[] getPSByTA(boolean TA);

	Date getCT();

	boolean getTA();

	boolean getTP();

	void setAutomaticSwitching(boolean automatic) throws MediaException;

	boolean getAutomaticSwitching();

	void setAutomaticTA(boolean automatic) throws MediaException;

	boolean getAutomaticTA();
}
