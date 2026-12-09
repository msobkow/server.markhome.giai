
// Description: Java JPA Factory interface for TableInfo.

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
 *	ISecureTableInfoFactory interface for TableInfo
 */
public interface ISecureTableInfoFactory extends ISecureProtTableInfoFactory
{

	/**
	 *	Allocate a primary history key for TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureTableInfoHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for TableInfo instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtTableInfoHPKey asProtected(ISecureTableInfoHPKey src);

	/**
	 *	Allocate a public primary history key for TableInfo instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubTableInfoHPKey asPublic(ISecureTableInfoHPKey src);

	/**
	 *	Allocate a TableNameIdx key over TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoByTableNameIdxKey newByTableNameIdxKey();

	/**
	 *	Allocate a protected TableNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoByTableNameIdxKey asProtected(ISecureTableInfoByTableNameIdxKey src);

	/**
	 *	Allocate a public TableNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoByTableNameIdxKey asPublic(ISecureTableInfoByTableNameIdxKey src);

	/**
	 *	Allocate a SuperNameIdx key over TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoBySuperNameIdxKey newBySuperNameIdxKey();

	/**
	 *	Allocate a protected SuperNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoBySuperNameIdxKey asProtected(ISecureTableInfoBySuperNameIdxKey src);

	/**
	 *	Allocate a public SuperNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoBySuperNameIdxKey asPublic(ISecureTableInfoBySuperNameIdxKey src);

	/**
	 *	Allocate a SchemaNameIdx key over TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoBySchemaNameIdxKey newBySchemaNameIdxKey();

	/**
	 *	Allocate a protected SchemaNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoBySchemaNameIdxKey asProtected(ISecureTableInfoBySchemaNameIdxKey src);

	/**
	 *	Allocate a public SchemaNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoBySchemaNameIdxKey asPublic(ISecureTableInfoBySchemaNameIdxKey src);

	/**
	 *	Allocate a SchemaBkCodeIdx key over TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoBySchemaBkCodeIdxKey newBySchemaBkCodeIdxKey();

	/**
	 *	Allocate a protected SchemaBkCodeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoBySchemaBkCodeIdxKey asProtected(ISecureTableInfoBySchemaBkCodeIdxKey src);

	/**
	 *	Allocate a public SchemaBkCodeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoBySchemaBkCodeIdxKey asPublic(ISecureTableInfoBySchemaBkCodeIdxKey src);

	/**
	 *	Allocate a SchemaRTCodeIdx key over TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoBySchemaRTCodeIdxKey newBySchemaRTCodeIdxKey();

	/**
	 *	Allocate a protected SchemaRTCodeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoBySchemaRTCodeIdxKey asProtected(ISecureTableInfoBySchemaRTCodeIdxKey src);

	/**
	 *	Allocate a public SchemaRTCodeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoBySchemaRTCodeIdxKey asPublic(ISecureTableInfoBySchemaRTCodeIdxKey src);

	/**
	 *	Allocate a TableInfo interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfo newRec();

	/**
	 *	Allocate a protected TableInfo interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfo asProtected(ISecureTableInfo src);

	/**
	 *	Allocate a public TableInfo interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfo asPublic(ISecureTableInfo src);

	/**
	 *	Allocate a TableInfo history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoH newHRec();

	/**
	 *	Allocate a protected TableInfo history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoH asProtected(ISecureTableInfoH src);

	/**
	 *	Allocate a public TableInfo history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoH asPublic(ISecureTableInfoH src);

}
