
// Description: Java 25 Factory service implementation for GelIterator JPA objects

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikb.jpa;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikb.*;

/*
 *	Java 25 Factory service implementation for GelIterator JPA objects.
 */
public class GiKbJpaGelIteratorFactoryService
    implements IGiKbGelIteratorFactory
{
    public GiKbJpaGelIteratorFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByBeforeIdxKey newByBeforeIdxKey() {
		IGiKbGelIteratorByBeforeIdxKey key = new GiKbJpaGelIteratorByBeforeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByBeforeIdxKey ensureByBeforeIdxKey(IGiKbGelIteratorByBeforeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByBeforeIdxKey) {
			return( (GiKbJpaGelIteratorByBeforeIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByBeforeIdxKey mapped = new GiKbJpaGelIteratorByBeforeIdxKey();
			mapped.setOptionalExpandBefore( key.getOptionalExpandBefore() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByFirstIdxKey newByFirstIdxKey() {
		IGiKbGelIteratorByFirstIdxKey key = new GiKbJpaGelIteratorByFirstIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByFirstIdxKey ensureByFirstIdxKey(IGiKbGelIteratorByFirstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByFirstIdxKey) {
			return( (GiKbJpaGelIteratorByFirstIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByFirstIdxKey mapped = new GiKbJpaGelIteratorByFirstIdxKey();
			mapped.setOptionalExpandFirst( key.getOptionalExpandFirst() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByEachIdxKey newByEachIdxKey() {
		IGiKbGelIteratorByEachIdxKey key = new GiKbJpaGelIteratorByEachIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByEachIdxKey ensureByEachIdxKey(IGiKbGelIteratorByEachIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByEachIdxKey) {
			return( (GiKbJpaGelIteratorByEachIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByEachIdxKey mapped = new GiKbJpaGelIteratorByEachIdxKey();
			mapped.setRequiredExpandEach( key.getRequiredExpandEach() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByLastIdxKey newByLastIdxKey() {
		IGiKbGelIteratorByLastIdxKey key = new GiKbJpaGelIteratorByLastIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByLastIdxKey ensureByLastIdxKey(IGiKbGelIteratorByLastIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByLastIdxKey) {
			return( (GiKbJpaGelIteratorByLastIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByLastIdxKey mapped = new GiKbJpaGelIteratorByLastIdxKey();
			mapped.setOptionalExpandLast( key.getOptionalExpandLast() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByLoneIdxKey newByLoneIdxKey() {
		IGiKbGelIteratorByLoneIdxKey key = new GiKbJpaGelIteratorByLoneIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByLoneIdxKey ensureByLoneIdxKey(IGiKbGelIteratorByLoneIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByLoneIdxKey) {
			return( (GiKbJpaGelIteratorByLoneIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByLoneIdxKey mapped = new GiKbJpaGelIteratorByLoneIdxKey();
			mapped.setOptionalExpandLone( key.getOptionalExpandLone() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByEmptyIdxKey newByEmptyIdxKey() {
		IGiKbGelIteratorByEmptyIdxKey key = new GiKbJpaGelIteratorByEmptyIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByEmptyIdxKey ensureByEmptyIdxKey(IGiKbGelIteratorByEmptyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByEmptyIdxKey) {
			return( (GiKbJpaGelIteratorByEmptyIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByEmptyIdxKey mapped = new GiKbJpaGelIteratorByEmptyIdxKey();
			mapped.setOptionalExpandEmpty( key.getOptionalExpandEmpty() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIterator newRec() {
        IGiKbGelIterator rec = new GiKbJpaGelIterator();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIterator ensureRec(IGiKbGelIterator rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGelIterator) {
			return( (GiKbJpaGelIterator)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbJpaGelIterator mapped = new GiKbJpaGelIterator();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelIterator",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelIterator");
			}
		}
	}

    @Override
    public IGiKbGelIteratorH newHRec() {
        IGiKbGelIteratorH hrec = new GiKbJpaGelIteratorH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorH ensureHRec(IGiKbGelIteratorH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGelIteratorH) {
			return( (GiKbJpaGelIteratorH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbJpaGelIteratorH mapped = new GiKbJpaGelIteratorH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelIterator",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelIterator");
			}
		}
	}
}
