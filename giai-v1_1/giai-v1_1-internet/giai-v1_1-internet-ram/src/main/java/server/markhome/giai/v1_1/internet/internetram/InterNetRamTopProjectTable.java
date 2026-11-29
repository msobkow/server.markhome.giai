
// Description: Java 25 in-memory RAM DbIO implementation for TopProject.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

package server.markhome.giai.v1_1.internet.internetram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import server.markhome.giai.v1_1.busmodel.busmodel.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	InterNetRamTopProjectTable in-memory RAM DbIO implementation
 *	for TopProject.
 */
public class InterNetRamTopProjectTable
	implements IInterNetTopProjectTable
{
	private IInterNetSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				InterNetBuffTopProject > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				InterNetBuffTopProject >();
	private Map< InterNetBuffTopProjectByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffTopProject >> dictByTenantIdx
		= new HashMap< InterNetBuffTopProjectByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffTopProject >>();
	private Map< InterNetBuffTopProjectByTopDomainIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffTopProject >> dictByTopDomainIdx
		= new HashMap< InterNetBuffTopProjectByTopDomainIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffTopProject >>();
	private Map< InterNetBuffTopProjectByNameIdxKey,
			InterNetBuffTopProject > dictByNameIdx
		= new HashMap< InterNetBuffTopProjectByNameIdxKey,
			InterNetBuffTopProject >();

	public InterNetRamTopProjectTable( IInterNetSchema argSchema ) {
		schema = argSchema;
	}

	public InterNetBuffTopProject ensureRec(IInterNetTopProject rec) {
		return (((InterNetBuffTopProjectFactoryService)(schema.getInterNetBuffFactory().getFactoryTopProject())).ensureRec(rec));
	}

	@Override
	public IInterNetTopProject createTopProject( ISecureAuthorization Authorization,
		IInterNetTopProject iBuff )
	{
		final String S_ProcName = "createTopProject";
		
		InterNetBuffTopProject Buff = (InterNetBuffTopProject)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextTopProjectIdGen();
		Buff.setRequiredId( pkey );
		InterNetBuffTopProjectByTenantIdxKey keyTenantIdx = (InterNetBuffTopProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffTopProjectByTopDomainIdxKey keyTopDomainIdx = (InterNetBuffTopProjectByTopDomainIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTopDomainIdxKey();
		keyTopDomainIdx.setRequiredTopDomainId( Buff.getRequiredTopDomainId() );

		InterNetBuffTopProjectByNameIdxKey keyNameIdx = (InterNetBuffTopProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByNameIdxKey();
		keyNameIdx.setRequiredTopDomainId( Buff.getRequiredTopDomainId() );
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"TopProjectNameIdx",
				"TopProjectNameIdx",
				keyNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTopDomain().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTopDomainId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"ParentTopDomain",
						"ParentTopDomain",
						"TopDomain",
						"TopDomain",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffTopProject > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopProject >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffTopProject > subdictTopDomainIdx;
		if( dictByTopDomainIdx.containsKey( keyTopDomainIdx ) ) {
			subdictTopDomainIdx = dictByTopDomainIdx.get( keyTopDomainIdx );
		}
		else {
			subdictTopDomainIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopProject >();
			dictByTopDomainIdx.put( keyTopDomainIdx, subdictTopDomainIdx );
		}
		subdictTopDomainIdx.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IInterNetTopProject.CLASS_CODE) {
				InterNetBuffTopProject retbuff = ((InterNetBuffTopProject)(schema.getInterNetBuffFactory().getFactoryTopProject().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IInterNetTopProject readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamTopProject.readDerived";
		IInterNetTopProject buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopProject lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamTopProject.lockDerived";
		IInterNetTopProject buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopProject[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "InterNetRamTopProject.readAllDerived";
		IInterNetTopProject[] retList = new IInterNetTopProject[ dictByPKey.values().size() ];
		Iterator< InterNetBuffTopProject > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IInterNetTopProject[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "InterNetRamTopProject.readDerivedByTenantIdx";
		InterNetBuffTopProjectByTenantIdxKey key = (InterNetBuffTopProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IInterNetTopProject[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffTopProject > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IInterNetTopProject[ subdictTenantIdx.size() ];
			Iterator< InterNetBuffTopProject > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffTopProject > subdictTenantIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopProject >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IInterNetTopProject[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetTopProject[] readDerivedByTopDomainIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TopDomainId )
	{
		final String S_ProcName = "InterNetRamTopProject.readDerivedByTopDomainIdx";
		InterNetBuffTopProjectByTopDomainIdxKey key = (InterNetBuffTopProjectByTopDomainIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTopDomainIdxKey();

		key.setRequiredTopDomainId( TopDomainId );
		IInterNetTopProject[] recArray;
		if( dictByTopDomainIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffTopProject > subdictTopDomainIdx
				= dictByTopDomainIdx.get( key );
			recArray = new IInterNetTopProject[ subdictTopDomainIdx.size() ];
			Iterator< InterNetBuffTopProject > iter = subdictTopDomainIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffTopProject > subdictTopDomainIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopProject >();
			dictByTopDomainIdx.put( key, subdictTopDomainIdx );
			recArray = new IInterNetTopProject[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetTopProject readDerivedByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TopDomainId,
		String Name )
	{
		final String S_ProcName = "InterNetRamTopProject.readDerivedByNameIdx";
		InterNetBuffTopProjectByNameIdxKey key = (InterNetBuffTopProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByNameIdxKey();

		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		IInterNetTopProject buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopProject readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 Id )
	{
		final String S_ProcName = "InterNetRamTopProject.readDerivedByIdIdx() ";
		IInterNetTopProject buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopProject readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamTopProject.readRec";
		IInterNetTopProject buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetTopProject.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopProject lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IInterNetTopProject buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetTopProject.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopProject[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "InterNetRamTopProject.readAllRec";
		IInterNetTopProject buff;
		ArrayList<IInterNetTopProject> filteredList = new ArrayList<IInterNetTopProject>();
		IInterNetTopProject[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetTopProject.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IInterNetTopProject[0] ) );
	}

	@Override
	public IInterNetTopProject readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 Id )
	{
		final String S_ProcName = "InterNetRamTopProject.readRecByIdIdx() ";
		IInterNetTopProject buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetTopProject.CLASS_CODE ) ) {
			return( (IInterNetTopProject)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetTopProject[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "InterNetRamTopProject.readRecByTenantIdx() ";
		IInterNetTopProject buff;
		ArrayList<IInterNetTopProject> filteredList = new ArrayList<IInterNetTopProject>();
		IInterNetTopProject[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetTopProject.CLASS_CODE ) ) {
				filteredList.add( (IInterNetTopProject)buff );
			}
		}
		return( filteredList.toArray( new IInterNetTopProject[0] ) );
	}

	@Override
	public IInterNetTopProject[] readRecByTopDomainIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TopDomainId )
	{
		final String S_ProcName = "InterNetRamTopProject.readRecByTopDomainIdx() ";
		IInterNetTopProject buff;
		ArrayList<IInterNetTopProject> filteredList = new ArrayList<IInterNetTopProject>();
		IInterNetTopProject[] buffList = readDerivedByTopDomainIdx( Authorization,
			TopDomainId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetTopProject.CLASS_CODE ) ) {
				filteredList.add( (IInterNetTopProject)buff );
			}
		}
		return( filteredList.toArray( new IInterNetTopProject[0] ) );
	}

	@Override
	public IInterNetTopProject readRecByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TopDomainId,
		String Name )
	{
		final String S_ProcName = "InterNetRamTopProject.readRecByNameIdx() ";
		IInterNetTopProject buff = readDerivedByNameIdx( Authorization,
			TopDomainId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetTopProject.CLASS_CODE ) ) {
			return( (IInterNetTopProject)buff );
		}
		else {
			return( null );
		}
	}

	public IInterNetTopProject updateTopProject( ISecureAuthorization Authorization,
		IInterNetTopProject iBuff )
	{
		InterNetBuffTopProject Buff = (InterNetBuffTopProject)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		InterNetBuffTopProject existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateTopProject",
				"Existing record not found",
				"Existing record not found",
				"TopProject",
				"TopProject",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateTopProject",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		InterNetBuffTopProjectByTenantIdxKey existingKeyTenantIdx = (InterNetBuffTopProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffTopProjectByTenantIdxKey newKeyTenantIdx = (InterNetBuffTopProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffTopProjectByTopDomainIdxKey existingKeyTopDomainIdx = (InterNetBuffTopProjectByTopDomainIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTopDomainIdxKey();
		existingKeyTopDomainIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );

		InterNetBuffTopProjectByTopDomainIdxKey newKeyTopDomainIdx = (InterNetBuffTopProjectByTopDomainIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTopDomainIdxKey();
		newKeyTopDomainIdx.setRequiredTopDomainId( Buff.getRequiredTopDomainId() );

		InterNetBuffTopProjectByNameIdxKey existingKeyNameIdx = (InterNetBuffTopProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByNameIdxKey();
		existingKeyNameIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffTopProjectByNameIdxKey newKeyNameIdx = (InterNetBuffTopProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByNameIdxKey();
		newKeyNameIdx.setRequiredTopDomainId( Buff.getRequiredTopDomainId() );
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateTopProject",
					"TopProjectNameIdx",
					"TopProjectNameIdx",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateTopProject",
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTopDomain().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTopDomainId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateTopProject",
						"Container",
						"Container",
						"ParentTopDomain",
						"ParentTopDomain",
						"TopDomain",
						"TopDomain",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, InterNetBuffTopProject > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTenantIdx.get( existingKeyTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantIdx.containsKey( newKeyTenantIdx ) ) {
			subdict = dictByTenantIdx.get( newKeyTenantIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopProject >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTopDomainIdx.get( existingKeyTopDomainIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTopDomainIdx.containsKey( newKeyTopDomainIdx ) ) {
			subdict = dictByTopDomainIdx.get( newKeyTopDomainIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopProject >();
			dictByTopDomainIdx.put( newKeyTopDomainIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteTopProject( ISecureAuthorization Authorization,
		IInterNetTopProject iBuff )
	{
		final String S_ProcName = "InterNetRamTopProjectTable.deleteTopProject() ";
		InterNetBuffTopProject Buff = (InterNetBuffTopProject)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		InterNetBuffTopProject existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteTopProject",
				pkey );
		}
					schema.getTableSubProject().deleteSubProjectByTopProjectIdx( Authorization,
						existing.getRequiredId() );
		InterNetBuffTopProjectByTenantIdxKey keyTenantIdx = (InterNetBuffTopProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffTopProjectByTopDomainIdxKey keyTopDomainIdx = (InterNetBuffTopProjectByTopDomainIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTopDomainIdxKey();
		keyTopDomainIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );

		InterNetBuffTopProjectByNameIdxKey keyNameIdx = (InterNetBuffTopProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByNameIdxKey();
		keyNameIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, InterNetBuffTopProject > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByTopDomainIdx.get( keyTopDomainIdx );
		subdict.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	@Override
	public void deleteTopProjectByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		InterNetBuffTopProject cur;
		LinkedList<InterNetBuffTopProject> matchSet = new LinkedList<InterNetBuffTopProject>();
		Iterator<InterNetBuffTopProject> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTopProject> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTopProject)(schema.getTableTopProject().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTopProject( Authorization, cur );
		}
	}

	@Override
	public void deleteTopProjectByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTenantId )
	{
		InterNetBuffTopProjectByTenantIdxKey key = (InterNetBuffTopProjectByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteTopProjectByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteTopProjectByTenantIdx( ISecureAuthorization Authorization,
		IInterNetTopProjectByTenantIdxKey argKey )
	{
		InterNetBuffTopProject cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffTopProject> matchSet = new LinkedList<InterNetBuffTopProject>();
		Iterator<InterNetBuffTopProject> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTopProject> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTopProject)(schema.getTableTopProject().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTopProject( Authorization, cur );
		}
	}

	@Override
	public void deleteTopProjectByTopDomainIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTopDomainId )
	{
		InterNetBuffTopProjectByTopDomainIdxKey key = (InterNetBuffTopProjectByTopDomainIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByTopDomainIdxKey();
		key.setRequiredTopDomainId( argTopDomainId );
		deleteTopProjectByTopDomainIdx( Authorization, key );
	}

	@Override
	public void deleteTopProjectByTopDomainIdx( ISecureAuthorization Authorization,
		IInterNetTopProjectByTopDomainIdxKey argKey )
	{
		InterNetBuffTopProject cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffTopProject> matchSet = new LinkedList<InterNetBuffTopProject>();
		Iterator<InterNetBuffTopProject> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTopProject> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTopProject)(schema.getTableTopProject().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTopProject( Authorization, cur );
		}
	}

	@Override
	public void deleteTopProjectByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTopDomainId,
		String argName )
	{
		InterNetBuffTopProjectByNameIdxKey key = (InterNetBuffTopProjectByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopProject().newByNameIdxKey();
		key.setRequiredTopDomainId( argTopDomainId );
		key.setRequiredName( argName );
		deleteTopProjectByNameIdx( Authorization, key );
	}

	@Override
	public void deleteTopProjectByNameIdx( ISecureAuthorization Authorization,
		IInterNetTopProjectByNameIdxKey argKey )
	{
		InterNetBuffTopProject cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffTopProject> matchSet = new LinkedList<InterNetBuffTopProject>();
		Iterator<InterNetBuffTopProject> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTopProject> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTopProject)(schema.getTableTopProject().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTopProject( Authorization, cur );
		}
	}
}
