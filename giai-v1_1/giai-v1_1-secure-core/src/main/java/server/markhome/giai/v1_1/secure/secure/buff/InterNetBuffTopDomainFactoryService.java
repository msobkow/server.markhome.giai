
// Description: Java 25 Factory service implementation for TopDomain buffers

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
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
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.internet.internetobj.*;

/*
 *	Java 25 Factory service implementation for TopDomain buffers.
 */
@Service("internet11BuffTopDomainFactoryService")
public class InterNetBuffTopDomainFactoryService
	implements IInterNetTopDomainFactory
{
	public InterNetBuffTopDomainFactoryService() {
	}

	@Override
	public IInterNetTopDomainHPKey newHPKey() {
		IInterNetTopDomainHPKey hpkey =
			new InterNetBuffTopDomainHPKey();
		return( hpkey );
	}

	public InterNetBuffTopDomainHPKey ensureHPKey(IInterNetTopDomainHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffTopDomainHPKey) {
			return( (InterNetBuffTopDomainHPKey)key );
		}
		else {
			InterNetBuffTopDomainHPKey mapped = new InterNetBuffTopDomainHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopDomainByTenantIdxKey newByTenantIdxKey() {
		IInterNetTopDomainByTenantIdxKey key =
			new InterNetBuffTopDomainByTenantIdxKey();
		return( key );
	}

	public InterNetBuffTopDomainByTenantIdxKey ensureByTenantIdxKey(IInterNetTopDomainByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopDomainByTenantIdxKey) {
			return( (InterNetBuffTopDomainByTenantIdxKey)key );
		}
		else {
			InterNetBuffTopDomainByTenantIdxKey mapped = new InterNetBuffTopDomainByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopDomainByTldIdxKey newByTldIdxKey() {
		IInterNetTopDomainByTldIdxKey key =
			new InterNetBuffTopDomainByTldIdxKey();
		return( key );
	}

	public InterNetBuffTopDomainByTldIdxKey ensureByTldIdxKey(IInterNetTopDomainByTldIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopDomainByTldIdxKey) {
			return( (InterNetBuffTopDomainByTldIdxKey)key );
		}
		else {
			InterNetBuffTopDomainByTldIdxKey mapped = new InterNetBuffTopDomainByTldIdxKey();
			mapped.setRequiredTldId( key.getRequiredTldId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopDomainByNameIdxKey newByNameIdxKey() {
		IInterNetTopDomainByNameIdxKey key =
			new InterNetBuffTopDomainByNameIdxKey();
		return( key );
	}

	public InterNetBuffTopDomainByNameIdxKey ensureByNameIdxKey(IInterNetTopDomainByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopDomainByNameIdxKey) {
			return( (InterNetBuffTopDomainByNameIdxKey)key );
		}
		else {
			InterNetBuffTopDomainByNameIdxKey mapped = new InterNetBuffTopDomainByNameIdxKey();
			mapped.setRequiredTldId( key.getRequiredTldId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopDomain newRec() {
		IInterNetTopDomain rec =
			new InterNetBuffTopDomain();
		return( rec );
	}

	public InterNetBuffTopDomain ensureRec(IInterNetTopDomain rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffTopDomain) {
			return ((InterNetBuffTopDomain)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetTopDomain.CLASS_CODE: {
					InterNetBuffTopDomain mapped = new InterNetBuffTopDomain();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopDomain",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopDomain");
			}
		}
	}

	@Override
	public IInterNetTopDomainH newHRec() {
		IInterNetTopDomainH hrec =
			new InterNetBuffTopDomainH();
		return( hrec );
	}

	public InterNetBuffTopDomainH ensureHRec(IInterNetTopDomainH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffTopDomainH) {
			return ((InterNetBuffTopDomainH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetTopDomain.CLASS_CODE: {
					InterNetBuffTopDomainH mapped = new InterNetBuffTopDomainH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopDomain",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopDomain");
			}
		}
	}
}
