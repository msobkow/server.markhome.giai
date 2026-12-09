// Description: Java 25 Instance Edit Object interface for InterNet SecSession.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
 */

package server.markhome.giai.v1_1.internet.internetobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface IInterNetSecSessionEditObj
	extends IInterNetSecSessionObj, ISecureSecSessionEditObj
{
	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecureSecSessionObj create();

	/*
	 *	Update the instance.
	 */
	SecureSecSessionEditObj update();

	/**
	 *	Get the ISecureSecUserObj instance referenced by the SecUser key.
	 *
	 *	@return	The ISecureSecUserObj instance referenced by the SecUser key.
	 */
	ISecureSecUserObj getRequiredContainerSecUser();

	/**
	 *	Get the required ISecureSecUserObj instance referenced by the SecUser key.
	 *
	 *	@return	The required ISecureSecUserObj instance referenced by the SecUser key.
	 */
	ISecureSecUserObj getRequiredContainerSecUser( boolean forceRead );

	/**
	 *	Set the ISecureSecUserObj instance referenced by the SecUser key.
	 *
	 *	@param	value	the ISecureSecUserObj instance to be referenced by the SecUser key.
	 */
	void setRequiredContainerSecUser( ISecureSecUserObj value );

	/**
	 *	Get the ISecureSecUserObj instance referenced by the SecProxy key.
	 *
	 *	@return	The ISecureSecUserObj instance referenced by the SecProxy key.
	 */
	ISecureSecUserObj getRequiredParentSecProxy();

	/**
	 *	Get the required ISecureSecUserObj instance referenced by the SecProxy key.
	 *
	 *	@return	The required ISecureSecUserObj instance referenced by the SecProxy key.
	 */
	ISecureSecUserObj getRequiredParentSecProxy( boolean forceRead );

	/**
	 *	Set the ISecureSecUserObj instance referenced by the SecProxy key.
	 *
	 *	@param	value	the ISecureSecUserObj instance to be referenced by the SecProxy key.
	 */
	void setRequiredParentSecProxy( ISecureSecUserObj value );

	public void copyRecToOrig();
	public void copyOrigToRec();

}
