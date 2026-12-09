// Description: Java 25 Instance Edit Object interface for Secure TableInfo.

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

package server.markhome.giai.v1_1.secure.secureobj;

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
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public interface ISecureTableInfoEditObj
	extends ISecureTableInfoObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base ISecureTableInfoObj.
	 */
	ISecureTableInfoObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a ISecureTableInfoObj.
	 */
	ISecureTableInfoObj getOrigAsTableInfo();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecureTableInfoObj create();

	/*
	 *	Update the instance.
	 */
	SecureTableInfoEditObj update();

	/*
	 *	Delete the instance.
	 */
	SecureTableInfoEditObj deleteInstance();

	/**
	 *	Get the ISecureTableInfoObj instance referenced by the SuperRef key.
	 *
	 *	@return	The ISecureTableInfoObj instance referenced by the SuperRef key.
	 */
	ISecureTableInfoObj getOptionalParentSuperRef();

	/**
	 *	Get the optional ISecureTableInfoObj instance referenced by the SuperRef key.
	 *
	 *	@return	The optional ISecureTableInfoObj instance referenced by the SuperRef key.
	 */
	ISecureTableInfoObj getOptionalParentSuperRef( boolean forceRead );

	/**
	 *	Set the ISecureTableInfoObj instance referenced by the SuperRef key.
	 *
	 *	@param	value	the ISecureTableInfoObj instance to be referenced by the SuperRef key.
	 */
	void setOptionalParentSuperRef( ISecureTableInfoObj value );

	/**
	 *	Get a list ISecureTableInfoObj instances referenced by the SubRefs key.
	 *
	 *	@return	The (potentially empty) list of ISecureTableInfoObj instances referenced by the SubRefs key.
	 */
	List<ISecureTableInfoObj> getOptionalChildrenSubRefs();

	/**
	 *	Get the required int attribute TableInfoId.
	 *
	 *	@return	The required int attribute TableInfoId.
	 */
	int getRequiredTableInfoId();

	/**
	 *	Set the required int attribute TableInfoId.
	 *
	 *	@param value The required int attribute TableInfoId value to be applied.
	 */
	void setRequiredTableInfoId(int value);

	/**
	 *	Get the required String attribute SchemaName.
	 *
	 *	@return	The required String attribute SchemaName.
	 */
	String getRequiredSchemaName();

	/**
	 *	Set the required String attribute SchemaName.
	 *
	 *	@param value The required String attribute SchemaName value to be applied.
	 */
	void setRequiredSchemaName(String value);

	/**
	 *	Get the required String attribute TableName.
	 *
	 *	@return	The required String attribute TableName.
	 */
	String getRequiredTableName();

	/**
	 *	Set the required String attribute TableName.
	 *
	 *	@param value The required String attribute TableName value to be applied.
	 */
	void setRequiredTableName(String value);

	/**
	 *	Get the optional String attribute SuperName.
	 *
	 *	@return	The optional String attribute SuperName.
	 */
	String getOptionalSuperName();

	/**
	 *	Get the required int attribute BackingClassCode.
	 *
	 *	@return	The required int attribute BackingClassCode.
	 */
	int getRequiredBackingClassCode();

	/**
	 *	Set the required int attribute BackingClassCode.
	 *
	 *	@param value The required int attribute BackingClassCode value to be applied.
	 */
	void setRequiredBackingClassCode(int value);

	/**
	 *	Get the required int attribute RuntimeClassCode.
	 *
	 *	@return	The required int attribute RuntimeClassCode.
	 */
	int getRequiredRuntimeClassCode();

	/**
	 *	Set the required int attribute RuntimeClassCode.
	 *
	 *	@param value The required int attribute RuntimeClassCode value to be applied.
	 */
	void setRequiredRuntimeClassCode(int value);

	/**
	 *	Get the required boolean attribute HasHistory.
	 *
	 *	@return	The required boolean attribute HasHistory.
	 */
	boolean getRequiredHasHistory();

	/**
	 *	Set the required boolean attribute HasHistory.
	 *
	 *	@param value The required boolean attribute HasHistory value to be applied.
	 */
	void setRequiredHasHistory(boolean value);

	/**
	 *	Get the required boolean attribute IsMutable.
	 *
	 *	@return	The required boolean attribute IsMutable.
	 */
	boolean getRequiredIsMutable();

	/**
	 *	Set the required boolean attribute IsMutable.
	 *
	 *	@param value The required boolean attribute IsMutable value to be applied.
	 */
	void setRequiredIsMutable(boolean value);

	/**
	 *	Get the required String attribute SecScopeName.
	 *
	 *	@return	The required String attribute SecScopeName.
	 */
	String getRequiredSecScopeName();

	/**
	 *	Set the required String attribute SecScopeName.
	 *
	 *	@param value The required String attribute SecScopeName value to be applied.
	 */
	void setRequiredSecScopeName(String value);

	/**
	 *	Get the required String attribute CodeVis.
	 *
	 *	@return	The required String attribute CodeVis.
	 */
	String getRequiredCodeVis();

	/**
	 *	Set the required String attribute CodeVis.
	 *
	 *	@param value The required String attribute CodeVis value to be applied.
	 */
	void setRequiredCodeVis(String value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
