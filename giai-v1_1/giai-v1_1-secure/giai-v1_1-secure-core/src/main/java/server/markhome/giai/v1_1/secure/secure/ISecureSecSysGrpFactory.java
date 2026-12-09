
// Description: Java JPA Factory interface for SecSysGrp.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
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

package server.markhome.giai.v1_1.secure.secure;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secureprotobj.*;

/*
 *	ISecureSecSysGrpFactory interface for SecSysGrp
 */
public interface ISecureSecSysGrpFactory extends ISecureProtSecSysGrpFactory
{

	/**
	 *	Allocate a primary history key for SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecSysGrpHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecSysGrp instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecSysGrpHPKey asProtected(ISecureSecSysGrpHPKey src);

	/**
	 *	Allocate a public primary history key for SecSysGrp instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubSecSysGrpHPKey asPublic(ISecureSecSysGrpHPKey src);

	/**
	 *	Allocate a UNameIdx key over SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpByUNameIdxKey asProtected(ISecureSecSysGrpByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpByUNameIdxKey asPublic(ISecureSecSysGrpByUNameIdxKey src);

	/**
	 *	Allocate a SecLevelIdx key over SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpBySecLevelIdxKey newBySecLevelIdxKey();

	/**
	 *	Allocate a protected SecLevelIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpBySecLevelIdxKey asProtected(ISecureSecSysGrpBySecLevelIdxKey src);

	/**
	 *	Allocate a public SecLevelIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpBySecLevelIdxKey asPublic(ISecureSecSysGrpBySecLevelIdxKey src);

	/**
	 *	Allocate a SecSysGrp interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrp newRec();

	/**
	 *	Allocate a protected SecSysGrp interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrp asProtected(ISecureSecSysGrp src);

	/**
	 *	Allocate a public SecSysGrp interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrp asPublic(ISecureSecSysGrp src);

	/**
	 *	Allocate a SecSysGrp history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpH newHRec();

	/**
	 *	Allocate a protected SecSysGrp history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpH asProtected(ISecureSecSysGrpH src);

	/**
	 *	Allocate a public SecSysGrp history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpH asPublic(ISecureSecSysGrpH src);

}
