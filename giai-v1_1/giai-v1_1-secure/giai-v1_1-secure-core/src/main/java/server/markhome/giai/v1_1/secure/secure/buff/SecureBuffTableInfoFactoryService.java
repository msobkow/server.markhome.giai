
// Description: Java 25 Factory service implementation for TableInfo buffers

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

package server.markhome.giai.v1_1.secure.secure.buff;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secureobj.*;

/*
 *	Java 25 Factory service implementation for TableInfo buffers.
 */
@Service("secure11BuffTableInfoFactoryService")
public class SecureBuffTableInfoFactoryService
	implements ISecureTableInfoFactory
{
	public MovMemSysBuffTableInfoFactoryService() {
	}

	@Override
	public ISecureTableInfoHPKey newHPKey() {
		ISecureTableInfoHPKey hpkey =
			new SecureBuffTableInfoHPKey();
		return( hpkey );
	}

	public SecureBuffTableInfoHPKey ensureHPKey(ISecureTableInfoHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffTableInfoHPKey) {
			return( (SecureBuffTableInfoHPKey)key );
		}
		else {
			SecureBuffTableInfoHPKey mapped = new SecureBuffTableInfoHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTableInfoId( key.getRequiredTableInfoId() );
			return( mapped );
		}
	}

	@Override
	public ISecureTableInfoByTableNameIdxKey newByTableNameIdxKey() {
		ISecureTableInfoByTableNameIdxKey key =
			new SecureBuffTableInfoByTableNameIdxKey();
		return( key );
	}

	public SecureBuffTableInfoByTableNameIdxKey ensureByTableNameIdxKey(ISecureTableInfoByTableNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffTableInfoByTableNameIdxKey) {
			return( (SecureBuffTableInfoByTableNameIdxKey)key );
		}
		else {
			SecureBuffTableInfoByTableNameIdxKey mapped = new SecureBuffTableInfoByTableNameIdxKey();
			mapped.setRequiredTableName( key.getRequiredTableName() );
			return( mapped );
		}
	}

	@Override
	public ISecureTableInfoBySuperNameIdxKey newBySuperNameIdxKey() {
		ISecureTableInfoBySuperNameIdxKey key =
			new SecureBuffTableInfoBySuperNameIdxKey();
		return( key );
	}

	public SecureBuffTableInfoBySuperNameIdxKey ensureBySuperNameIdxKey(ISecureTableInfoBySuperNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffTableInfoBySuperNameIdxKey) {
			return( (SecureBuffTableInfoBySuperNameIdxKey)key );
		}
		else {
			SecureBuffTableInfoBySuperNameIdxKey mapped = new SecureBuffTableInfoBySuperNameIdxKey();
			mapped.setOptionalSuperName( key.getOptionalSuperName() );
			return( mapped );
		}
	}

	@Override
	public ISecureTableInfoBySchemaNameIdxKey newBySchemaNameIdxKey() {
		ISecureTableInfoBySchemaNameIdxKey key =
			new SecureBuffTableInfoBySchemaNameIdxKey();
		return( key );
	}

	public SecureBuffTableInfoBySchemaNameIdxKey ensureBySchemaNameIdxKey(ISecureTableInfoBySchemaNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffTableInfoBySchemaNameIdxKey) {
			return( (SecureBuffTableInfoBySchemaNameIdxKey)key );
		}
		else {
			SecureBuffTableInfoBySchemaNameIdxKey mapped = new SecureBuffTableInfoBySchemaNameIdxKey();
			mapped.setRequiredSchemaName( key.getRequiredSchemaName() );
			return( mapped );
		}
	}

	@Override
	public ISecureTableInfoBySchemaBkCodeIdxKey newBySchemaBkCodeIdxKey() {
		ISecureTableInfoBySchemaBkCodeIdxKey key =
			new SecureBuffTableInfoBySchemaBkCodeIdxKey();
		return( key );
	}

	public SecureBuffTableInfoBySchemaBkCodeIdxKey ensureBySchemaBkCodeIdxKey(ISecureTableInfoBySchemaBkCodeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffTableInfoBySchemaBkCodeIdxKey) {
			return( (SecureBuffTableInfoBySchemaBkCodeIdxKey)key );
		}
		else {
			SecureBuffTableInfoBySchemaBkCodeIdxKey mapped = new SecureBuffTableInfoBySchemaBkCodeIdxKey();
			mapped.setRequiredSchemaName( key.getRequiredSchemaName() );
			mapped.setRequiredBackingClassCode( key.getRequiredBackingClassCode() );
			return( mapped );
		}
	}

	@Override
	public ISecureTableInfoBySchemaRTCodeIdxKey newBySchemaRTCodeIdxKey() {
		ISecureTableInfoBySchemaRTCodeIdxKey key =
			new SecureBuffTableInfoBySchemaRTCodeIdxKey();
		return( key );
	}

	public SecureBuffTableInfoBySchemaRTCodeIdxKey ensureBySchemaRTCodeIdxKey(ISecureTableInfoBySchemaRTCodeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffTableInfoBySchemaRTCodeIdxKey) {
			return( (SecureBuffTableInfoBySchemaRTCodeIdxKey)key );
		}
		else {
			SecureBuffTableInfoBySchemaRTCodeIdxKey mapped = new SecureBuffTableInfoBySchemaRTCodeIdxKey();
			mapped.setRequiredRuntimeClassCode( key.getRequiredRuntimeClassCode() );
			return( mapped );
		}
	}

	@Override
	public ISecureTableInfo newRec() {
		ISecureTableInfo rec =
			new SecureBuffTableInfo();
		return( rec );
	}

	public SecureBuffTableInfo ensureRec(ISecureTableInfo rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffTableInfo) {
			return ((SecureBuffTableInfo)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureTableInfo.CLASS_CODE: {
					SecureBuffTableInfo mapped = new SecureBuffTableInfo();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureTableInfo",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureTableInfo");
			}
		}
	}

	@Override
	public ISecureTableInfoH newHRec() {
		ISecureTableInfoH hrec =
			new SecureBuffTableInfoH();
		return( hrec );
	}

	public SecureBuffTableInfoH ensureHRec(ISecureTableInfoH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffTableInfoH) {
			return ((SecureBuffTableInfoH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureTableInfo.CLASS_CODE: {
					SecureBuffTableInfoH mapped = new SecureBuffTableInfoH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureTableInfo",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureTableInfo");
			}
		}
	}
}
