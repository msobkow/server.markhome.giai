
// Description: Java 25 Factory service implementation for TableInfo buffers

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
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
	public SecureBuffTableInfoFactoryService() {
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
